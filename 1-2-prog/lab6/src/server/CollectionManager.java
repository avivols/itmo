package server;

import common.exceptions.MustNotBeEmptyException;
import common.exceptions.NotInDeclaredLimitsException;
import common.model.MusicBand;
import common.util.Console;
import common.util.FileManager;
import common.util.JsonParser;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.stream.Collectors;

/**
 * collection manager
 * manages PriorityBlickingQueue of MusicBand objects
 * responsible for loading and saving to file and crud operations
 */
public class CollectionManager {
    private PriorityBlockingQueue<MusicBand> collection;
    private LocalDateTime initializationDate;
    private final String fileName;
    private int nextId = 1;
    private static final String NEXT_ID_FILE = "next_id.txt";

    /**
     * creates manager and downloads data from file
     * @param fileName path to file containing collection
     */
    public CollectionManager(String fileName) {
        this.fileName = fileName;
        this.collection = new PriorityBlockingQueue<>();
        loadFromFile();
        loadNextId();
    }

    private void loadFromFile() {
        try {
            if (FileManager.fileExists(fileName)) {
                String json = FileManager.readFile(fileName);
                if (!json.trim().isEmpty()) {
                    MusicBand[] bands = JsonParser.fromJsonArray(json);
                    for (MusicBand band : bands) {
                        collection.add(band);
                        if (band.getId() >= nextId) {
                            nextId = band.getId() + 1;
                        }
                    }
                    Console.println("Коллекция загружена: " + collection.size() + " объектов");
                }
            }
            initializationDate = LocalDateTime.now();
        } catch (Exception e) {
            Console.printError("Файл коллекции повреждён: " + e.getMessage());
            collection = new PriorityBlockingQueue<>();
            initializationDate = LocalDateTime.now();
        }
    }

    private void loadNextId() {
        try {
            if (FileManager.fileExists(NEXT_ID_FILE)) {
                String content = FileManager.readFile(NEXT_ID_FILE).trim();
                if (!content.isEmpty()) {
                    nextId = Integer.parseInt(content);
                }
            }
        } catch (Exception e) {
            nextId = 1;
        }
    }

    /**
     * saves collection to bands.json
     * and saves current nuxtId to nextId.txt
     */
    public void saveToFile() {
        try {
            synchronized (collection) {
                MusicBand[] array = collection.toArray(new MusicBand[0]);
                String json = JsonParser.toJson(array);
                FileManager.writeFile(fileName, json);
                FileManager.writeFile(NEXT_ID_FILE, String.valueOf(nextId));
            }
            Console.println("Коллекция сохранена в " + fileName);
        } catch (IOException e) {
            Console.printError("Ошибка сохранения: " + e.getMessage());
        }
    }

    /**
     * generates unique id and increments the count
     * @return new id
     */
    public int getNextId() {
        return nextId++;
    }

    public PriorityBlockingQueue<MusicBand> getCollection() {
        return collection;
    }

    public LocalDateTime getInitializationDate() {
        return initializationDate;
    }

    /**
     * adds band to collection, giving it an id
     * @param band band for adding
     * @return true if success
     */
    public boolean add(MusicBand band) {
        try {
            band.setId(getNextId());
            return collection.add(band);
        } catch (Exception e) {
            Console.printError("Ошибка добавления: " + e.getMessage());
            return false;
        }
    }

    /**
     * updates band by id
     * @param id band id
     * @param newBand new data
     * @return true if success
     */
    public boolean updateById(int id, MusicBand newBand) {
        try {
            Optional<MusicBand> existing = collection.stream()
                    .filter(b -> b.getId() == id)
                    .findFirst();

            if (existing.isPresent()) {
                collection.remove(existing.get());
                newBand.setId(id);
                newBand.setCreationDate(existing.get().getCreationDate());
                collection.add(newBand);
                return true;
            }
            return false;
        } catch (Exception e) {
            Console.printError("Ошибка обновления: " + e.getMessage());
            return false;
        }
    }

    /**
     * removes band by id
     * @param id band id
     * @return true if success
     */
    public boolean removeById(int id) {
        try {
            return collection.removeIf(b -> b.getId() == id);
        } catch (Exception e) {
            Console.printError("Ошибка удаления: " + e.getMessage());
            return false;
        }
    }

    public void clear() {
        collection.clear();
    }

    public MusicBand removeFirst() {
        return collection.poll();
    }

    public MusicBand removeHead() {
        return collection.poll();
    }

    /**
     * filters elements by the prefix
     * @param prefix prefix of the name
     * @return filtered and sorted list
     */
    public List<MusicBand> filterStartsWithName(String prefix) {
        return collection.stream()
                .filter(b -> b.getName().startsWith(prefix))
                .sorted(Comparator.comparing(MusicBand::getName))
                .collect(Collectors.toList());
    }

    public List<MusicBand> getSortedAscending() {
        return collection.stream()
                .sorted(Comparator.comparing(MusicBand::getName))
                .collect(Collectors.toList());
    }

    public List<MusicBand> getSortedDescending() {
        return collection.stream()
                .sorted(Comparator.comparing(MusicBand::getName).reversed())
                .collect(Collectors.toList());
    }

    /**
     * returns string info about collection
     * @return info text
     */
    public String getInfo() {
        return "Тип: PriorityBlockingQueue\n" +
                "Дата инициализации: " + initializationDate + "\n" +
                "Количество элементов: " + collection.size();
    }

    /**
     * returns string view of all elements
     * @return list of elements in the string view
     */
    public String show() {
        if (collection.isEmpty()){
            return "Коллекция пуста";
        }
        return collection.stream()
                .sorted(Comparator.comparing(MusicBand::getName))
                .map(MusicBand::toString)
                .collect(Collectors.joining("\n"));
    }

    public int size() {
        return collection.size();
    }
}
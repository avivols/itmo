package managers;

import model.MusicBand;
import util.InputReader;
import util.Console;
import util.JsonParser;

import java.time.LocalDateTime;
import java.util.PriorityQueue;

/**
 * Manager for MusicBand collection
 * Uses PriorityQueue fot automatic sorting by id
 */
public class CollectionManager {
    private PriorityQueue<MusicBand> collection;
    private LocalDateTime initializationDate;
    private String fileName;
    private int nextId = 1;
    private InputReader inputReader;

    /**
     * @param fileName file name from FILE_NAME env variable
     * @param inputReader the input reader for user input
     */
    public CollectionManager(String fileName, InputReader inputReader){
        this.fileName = fileName;
        this.inputReader = inputReader;
        this.collection = new PriorityQueue<>();
        loadFromFile();
    }

    /**
     * Loads collection from Json file
     */
    private void loadFromFile(){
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
                }
            }
            initializationDate = LocalDateTime.now();
            Console.println("Коллекция загружена из файла " + fileName);
        } catch (Exception e) {
            Console.printError("Ошибка при чтении: " + e.getMessage());
            initializationDate = LocalDateTime.now();
        }
    }

    /**
     * Saves collection to json file
     */
    public void saveToFile(){
        try {
            MusicBand[] array = collection.toArray(new MusicBand[0]);
            String json = JsonParser.toJson(array);
            FileManager.writeFile(fileName, json);
            Console.println("Коллекция сохранена в файл " + fileName);
        } catch (Exception e){
            Console.printError("Ошибка записи: "+ e.getMessage());
        }
    }

    /**
     * @param band the MusicBand to add
     * @return true if added successfully
     */
    public boolean add(MusicBand band){
        try{
            band.setId(nextId++);
            return collection.add(band);
        } catch (Exception e){
            Console.printError("Ошибка добавления: "+e.getMessage());
            return false;
        }
    }

    /**
     * @param id the element to update
     * @param newBand the new data
     * @return true if found and updated
     */
    public boolean update(int id, MusicBand newBand) {
        MusicBand found = findById(id);
        if (found == null) return false;
        collection.remove(found);
        try {
            newBand.setId(id);
            newBand.setCreationDate(found.getCreationDate());
        } catch (Exception e) {
            Console.printError("Ошибка обновления: " + e.getMessage());
            return false;
        }
        return collection.add(newBand);
    }

    /**
     * @param id the element id to remove
     * @return true if removed
     */
    public boolean removeById(int id) {
        MusicBand found = findById(id);
        if (found == null) return false;
        return collection.remove(found);
    }

    /**
     * @param id the element id to find
     * @return the MusicBand or null
     */
    public MusicBand findById(int id) {
        for (MusicBand band : collection) {
            if (band.getId() == id) return band;
        }
        return null;
    }

    /**
     * Clears the collection
     */
    public void clear() {
        collection.clear();
    }

    /**
     * @return the PriorityQueue of MusicBand
     */
    public PriorityQueue<MusicBand> getCollection() {
        return collection;
    }

    /**
     * @return info string about the collection
     */
    public String getInfo() {
        return "Тип: PriorityQueue<MusicBand>\n" +
                "Дата инициализации: " + initializationDate + "\n" +
                "Количество элементов: " + collection.size();
    }

    /**
     * @return the first element without removing
     */
    public MusicBand peekFirst() {
        return collection.peek();
    }

    /**
     * @return the first element and removes it
     */
    public MusicBand pollFirst() {
        return collection.poll();
    }

    /**
     * @return true if collection is empty
     */
    public boolean isEmpty() {
        return collection.isEmpty();
    }

    /**
     * @return the InputReader for user input
     */
    public InputReader getInputReader() {
        return inputReader;
    }

    /**
     * @return the number of elements
     */
    public int size() {
        return collection.size();
    }
}

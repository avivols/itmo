package server;

import common.model.MusicBand;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

/**
 * collection manager
 * manages PriorityBlockingQueue of MusicBand objects
 * uses ReentrantLock for thread safe access
 */
public class CollectionManager {
    private final PriorityBlockingQueue<MusicBand> collection = new PriorityBlockingQueue<>();
    private final LocalDateTime initializationDate = LocalDateTime.now();
    private final ReentrantLock lock = new ReentrantLock();

    /**
     * loads collection from database into memory
     * @param db database manager to load from
     */
    public void loadFromDatabase(DatabaseManager db) {
        lock.lock();
        try {
            collection.clear();
            collection.addAll(db.loadAll());
        } finally {
            lock.unlock();
        }
    }

    /**
     * adds band to in-memory collection
     * should be called only after successful insert into db
     * @param band band to add
     * @return true if success
     */
    public boolean add(MusicBand band) {
        lock.lock();
        try {
            return collection.add(band);
        } finally {
            lock.unlock();
        }
    }

    /**
     * updates band by id in memory
     * only allowed if requester is the owner
     * @param id band id
     * @param newBand new data
     * @return true if success
     */
    public boolean updateById(int id, MusicBand newBand) {
        lock.lock();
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
            return false;
        } finally {
            lock.unlock();
        }
    }

    /**
     * removes band by id from memory
     * only removes if requester is the owner
     * @param id band id
     * @param requesterLogin login of the user requesting removal
     * @return true if removed
     */
    public boolean removeById(int id, String requesterLogin) {
        lock.lock();
        try {
            return collection.removeIf(
                    b -> b.getId() == id && b.getOwnerLogin().equals(requesterLogin)
            );
        } finally {
            lock.unlock();
        }
    }

    /**
     * removes all bands owned by the given user from memory
     * @param ownerLogin login of the owner
     */
    public void clearByOwner(String ownerLogin) {
        lock.lock();
        try {
            collection.removeIf(b -> ownerLogin.equals(b.getOwnerLogin()));
        } finally {
            lock.unlock();
        }
    }

    /**
     * removes and returns first band owned by requester
     * @param requesterLogin login of the requesting user
     * @return removed band or null if none found
     */
    public MusicBand removeFirst(String requesterLogin) {
        lock.lock();
        try {
            Optional<MusicBand> first = collection.stream()
                    .filter(b -> requesterLogin.equals(b.getOwnerLogin()))
                    .findFirst();
            if (first.isPresent()) {
                collection.remove(first.get());
                return first.get();
            }
            return null;
        } finally {
            lock.unlock();
        }
    }

    /**
     * alias for removeFirst
     * @param requesterLogin login of the requesting user
     * @return removed band or null if none found
     */
    public MusicBand removeHead(String requesterLogin) {
        return removeFirst(requesterLogin);
    }

    /**
     * returns first band owned by the given user without removing it
     * @param ownerLogin owner login to filter by
     * @return first matching band or null
     */
    public MusicBand peekFirst(String ownerLogin) {
        lock.lock();
        try {
            return collection.stream()
                    .filter(b -> ownerLogin.equals(b.getOwnerLogin()))
                    .findFirst()
                    .orElse(null);
        } finally {
            lock.unlock();
        }
    }

    /**
     * filters elements by name prefix
     * @param prefix prefix to filter by
     * @return filtered and sorted list
     */
    public List<MusicBand> filterStartsWithName(String prefix) {
        lock.lock();
        try {
            return collection.stream()
                    .filter(b -> b.getName().startsWith(prefix))
                    .sorted(Comparator.comparing(MusicBand::getName))
                    .collect(Collectors.toList());
        } finally {
            lock.unlock();
        }
    }

    /**
     * returns all elements sorted ascending by name
     * @return sorted list
     */
    public List<MusicBand> getSortedAscending() {
        lock.lock();
        try {
            return collection.stream()
                    .sorted(Comparator.comparing(MusicBand::getName))
                    .collect(Collectors.toList());
        } finally {
            lock.unlock();
        }
    }

    /**
     * returns all elements sorted descending by name
     * @return sorted list
     */
    public List<MusicBand> getSortedDescending() {
        lock.lock();
        try {
            return collection.stream()
                    .sorted(Comparator.comparing(MusicBand::getName).reversed())
                    .collect(Collectors.toList());
        } finally {
            lock.unlock();
        }
    }

    /**
     * returns string info about collection
     * @return info text
     */
    public String getInfo() {
        lock.lock();
        try {
            return "Тип: PriorityBlockingQueue\n" +
                    "Дата инициализации: " + initializationDate + "\n" +
                    "Количество элементов: " + collection.size();
        } finally {
            lock.unlock();
        }
    }

    /**
     * returns string view of all elements sorted by name
     * @return list of elements as string
     */
    public String show() {
        lock.lock();
        try {
            if (collection.isEmpty()) return "Коллекция пуста";
            return collection.stream()
                    .sorted(Comparator.comparing(MusicBand::getName))
                    .map(MusicBand::toString)
                    .collect(Collectors.joining("\n"));
        } finally {
            lock.unlock();
        }
    }

    /**
     * returns current collection size
     * @return number of elements
     */
    public int size() {
        lock.lock();
        try {
            return collection.size();
        } finally {
            lock.unlock();
        }
    }

    /**
     * returns raw collection reference
     * @return underlying PriorityBlockingQueue
     */
    public PriorityBlockingQueue<MusicBand> getCollection() {
        return collection;
    }
}
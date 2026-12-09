package common.commands;
import common.model.MusicBand;
import server.CollectionManager;
import java.io.Serializable;

/**
 * command that removes and returns the first element from priority queue
 */
public class RemoveFirstCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;

    public RemoveFirstCommand() {
        super("remove_first", "удалить первый элемент из коллекции");
    }

    public RemoveFirstCommand(CollectionManager collectionManager) {
        super("remove_first", "удалить первый элемент из коллекции");
        this.collectionManager = collectionManager;
    }
    /** injects collection manager for server-side execution */
    public void setCollectionManager(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * polls head element from queue and returns it
     * @return removed band details or empty collection message
     */
    @Override
    public Response execute() {
        if (collectionManager == null) return new Response("Ошибка: CollectionManager не установлен", false);
        MusicBand band = collectionManager.removeFirst();
        return new Response(band != null ? "Удалён первый элемент: " + band : "Коллекция пуста", band != null);
    }
}
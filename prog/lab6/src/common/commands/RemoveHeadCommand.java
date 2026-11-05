package common.commands;
import common.model.MusicBand;
import server.CollectionManager;
import java.io.Serializable;

/**
 * command that displays and removes the first element from collection
 */
public class RemoveHeadCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;

    public RemoveHeadCommand() {
        super("remove_head", "вывести первый элемент коллекции и удалить его");
    }

    public RemoveHeadCommand(CollectionManager collectionManager) {
        super("remove_head", "вывести первый элемент коллекции и удалить его");
        this.collectionManager = collectionManager;
    }
    /** injects collection manager for server-side execution */
    public void setCollectionManager(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * retrieves and removes head element, returns its string representation
     * @return removed band info or empty collection message
     */
    @Override
    public Response execute() {
        if (collectionManager == null) return new Response("Ошибка: CollectionManager не установлен", false);
        MusicBand band = collectionManager.removeHead();
        return new Response(band != null ? band.toString() : "Коллекция пуста", band != null);
    }
}
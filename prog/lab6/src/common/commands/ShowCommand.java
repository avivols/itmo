package common.commands;
import server.CollectionManager;
import java.io.Serializable;

/**
 * command that displays all collection elements
 */
public class ShowCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;

    public ShowCommand() {
        super("show", "вывести все элементы коллекции в строковом представлении");
    }

    public ShowCommand(CollectionManager collectionManager) {
        super("show", "вывести все элементы коллекции в строковом представлении");
        this.collectionManager = collectionManager;
    }

    /** injects collection manager for execution */
    public void setCollectionManager(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * generates sorted string representation of all bands
     * @return formatted list or "collection is empty" message
     */
    @Override
    public Response execute() {
        if (collectionManager == null) return new Response("Ошибка: CollectionManager не установлен", false);
        return new Response(collectionManager.show(), true);
    }
}
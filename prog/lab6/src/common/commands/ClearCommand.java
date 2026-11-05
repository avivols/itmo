package common.commands;
import server.CollectionManager;
import java.io.Serializable;

/**
 * command that removes all elements from the collection
 */
public class ClearCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;

    public ClearCommand() {
        super("clear", "очистить коллекцию");
    }

    public ClearCommand(CollectionManager collectionManager) {
        super("clear", "очистить коллекцию");
        this.collectionManager = collectionManager;
    }

    /**
     * injects collection manager for execution
     */
    public void setCollectionManager(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * empties the collection
     * @return success confirmation message
     */
    @Override
    public Response execute() {
        if (collectionManager == null) return new Response("Ошибка: CollectionManager не установлен", false);
        collectionManager.clear();
        return new Response("Коллекция очищена", true);
    }
}
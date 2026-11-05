package common.commands;

import server.CollectionManager;

import java.io.Serializable;

/**
 * command that display info about the collection
 */
public class InfoCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;

    private transient CollectionManager collectionManager;

    public InfoCommand() {
        super("info", "вывести информацию о коллекции (тип, дата инициализации, количество элементов)");
    }

    public InfoCommand(CollectionManager collectionManager) {
        super("info", "вывести информацию о коллекции (тип, дата инициализации, количество элементов)");
        this.collectionManager = collectionManager;
    }

    /** injects collection manager for execution */
    public void setCollectionManager(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * returns info about the collection
     * @return info text with type, initialization date, number of elements
     */
    @Override
    public Response execute() {
        if (collectionManager == null) {
            return new Response("Ошибка: CollectionManager не установлен", false);
        }
        return new Response(collectionManager.getInfo(), true);
    }
}
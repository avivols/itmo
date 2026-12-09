package common.commands;
import server.CollectionManager;
import java.io.Serializable;

/**
 * command that persists collection to json file
 * server-only command, not available for client
 */
public class SaveCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;

    public SaveCommand() { super("save", "сохранить в файл (только сервер)"); }
    public SaveCommand(CollectionManager cm) {
        this();
        this.collectionManager = cm;
    }
    /** inject collection manager for file i/o execution */
    public void setCollectionManager(CollectionManager cm) { this.collectionManager = cm; }

    /**
     * triggers saveToFile() on collection manager
     * @return confirmation message or error description
     */
    @Override
    public Response execute() {
        if (collectionManager == null) return new Response("Ошибка: CM не установлен", false);
        collectionManager.saveToFile();
        return new Response("Сохранено", true);
    }
}
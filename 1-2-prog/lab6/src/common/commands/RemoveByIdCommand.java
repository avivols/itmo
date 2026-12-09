package common.commands;
import server.CollectionManager;
import java.io.Serializable;
/** command that removes a band from collection by id */
public class RemoveByIdCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;
    private int id;

    public RemoveByIdCommand() { super("remove_by_id", "удалить по id"); }
    public RemoveByIdCommand(int id) {
        this();
        this.id = id;
    }

    public RemoveByIdCommand(CollectionManager cm) {
        this();
        this.collectionManager = cm;
    }
    /** inject collection manager for execution */
    public void setCollectionManager(CollectionManager cm) { this.collectionManager = cm; }
    public int getId() { return id; }

    /**
     * removes matching band from priority queue
     * @return success response or "not found" error
     */
    @Override
    public Response execute() {
        if (collectionManager == null) return new Response("Ошибка: CM не установлен", false);
        boolean ok = collectionManager.removeById(id);
        return new Response(ok ? "Удалено id=" + id : "Не найдено", ok);
    }
}
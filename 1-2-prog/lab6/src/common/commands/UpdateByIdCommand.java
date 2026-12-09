package common.commands;
import common.model.MusicBand;
import server.CollectionManager;
import java.io.Serializable;

/**
 * command that update an existing band by its id
 */
public class UpdateByIdCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;
    private int id;
    private MusicBand newBand;

    public UpdateByIdCommand() { super("update", "обновить по id"); }
    public UpdateByIdCommand(int id, MusicBand newBand) {
        this();
        this.id = id;
        this.newBand = newBand;
    }

    public UpdateByIdCommand(CollectionManager cm) {
        this();
        this.collectionManager = cm;
    }

    /**
     * inject collection manager for server side execution
     */
    public void setCollectionManager(CollectionManager cm) { this.collectionManager = cm; }
    public int getId() { return id; }
    public MusicBand getNewBand() { return newBand; }

    /**
     * executes the command
     * @return success response or not found error
     */
    @Override
    public Response execute() {
        if (collectionManager == null || newBand == null) return new Response("Ошибка данных", false);
        boolean ok = collectionManager.updateById(id, newBand);
        return new Response(ok ? "Обновлено id=" + id : "Не найдено", ok);
    }
}
package common.commands;
import common.model.MusicBand;
import server.CollectionManager;
import java.io.Serializable;

/**
 * command of adding a new element to the collection
 */
public class AddCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;
    private MusicBand band;

    public AddCommand() { super("add", "добавить новый элемент"); }

    /**
     * constructor for the client
     */
    public AddCommand(MusicBand band) { this(); this.band = band; }

    /**
     * constructor for the server
     */
    public AddCommand(CollectionManager cm) { this(); this.collectionManager = cm; }

    /**
     * injects server-side collection manager for execution
     * @param cm active data handler
     */
    public void setCollectionManager(CollectionManager cm) { this.collectionManager = cm; }
    public MusicBand getBand() { return band; }

    /**
     * executes addition logic
     * @return success response with new id or error message
     */
    @Override
    public Response execute() {
        if (collectionManager == null || band == null) return new Response("Ошибка данных", false);
        boolean ok = collectionManager.add(band);
        return new Response(ok ? "Добавлено с id=" + band.getId() : "Ошибка добавления", ok);
    }
}
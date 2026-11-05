package common.commands;

import common.model.MusicBand;
import server.CollectionManager;
import server.DatabaseManager;
import java.io.Serializable;

/**
 * command of adding a new element to the collection
 * inserts into db first, then updates in-memory collection on success
 */
public class AddCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;
    private transient DatabaseManager databaseManager;
    private transient String ownerLogin;
    private MusicBand band;

    public AddCommand() { super("add", "добавить новый элемент"); }

    /**
     * constructor for the client
     * @param band band to add
     */
    public AddCommand(MusicBand band) { this(); this.band = band; }

    /**
     * constructor for the server
     * @param cm collection manager
     */
    public AddCommand(CollectionManager cm) { this(); this.collectionManager = cm; }

    /**
     * injects server-side collection manager
     * @param cm active collection handler
     */
    public void setCollectionManager(CollectionManager cm) { this.collectionManager = cm; }

    /**
     * injects database manager for persistent storage
     * @param dm database manager
     */
    public void setDatabaseManager(DatabaseManager dm) { this.databaseManager = dm; }

    /**
     * sets the login of the user who owns this band
     * @param login owner login
     */
    public void setOwnerLogin(String login) { this.ownerLogin = login; }

    /** @return band to be added */
    public MusicBand getBand() { return band; }

    /**
     * inserts band into db first, then adds to in-memory collection
     * @return success response with new id or error message
     */
    @Override
    public Response execute() {
        if (collectionManager == null || databaseManager == null || band == null)
            return new Response("Ошибка данных", false);

        band.setOwnerLogin(ownerLogin);

        Long generatedId = databaseManager.insertBand(band);
        if (generatedId == null)
            return new Response("Ошибка добавления в БД", false);

        try {
            band.setId(generatedId.intValue());
        } catch (Exception e) {
            return new Response("Ошибка установки id: " + e.getMessage(), false);
        }

        collectionManager.add(band);
        return new Response("Добавлено с id=" + generatedId, true);
    }
}
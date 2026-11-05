package common.commands;

import common.model.MusicBand;
import server.CollectionManager;
import server.DatabaseManager;
import java.io.Serializable;

/**
 * command that updates an existing band by its id
 * only the owner can update their own bands
 */
public class UpdateByIdCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;
    private transient DatabaseManager databaseManager;
    private transient String ownerLogin;
    private int id;
    private MusicBand newBand;

    public UpdateByIdCommand() { super("update", "обновить по id"); }

    /**
     * constructor for the client
     * @param id id of band to update
     * @param newBand new band data
     */
    public UpdateByIdCommand(int id, MusicBand newBand) { this(); this.id = id; this.newBand = newBand; }

    /**
     * constructor for the server
     * @param cm collection manager
     */
    public UpdateByIdCommand(CollectionManager cm) { this(); this.collectionManager = cm; }

    /**
     * injects collection manager for in-memory update
     * @param cm collection manager
     */
    public void setCollectionManager(CollectionManager cm) { this.collectionManager = cm; }

    /**
     * injects database manager for persistent update
     * @param dm database manager
     */
    public void setDatabaseManager(DatabaseManager dm) { this.databaseManager = dm; }

    /**
     * sets login of the requesting user for ownership check
     * @param login requester login
     */
    public void setOwnerLogin(String login) { this.ownerLogin = login; }

    /** @return id of band to update */
    public int getId() { return id; }

    /** @return new band data */
    public MusicBand getNewBand() { return newBand; }

    /**
     * updates in db first, then updates in-memory collection if successful
     * @return success response or not found / permission error
     */
    @Override
    public Response execute() {
        if (collectionManager == null || databaseManager == null || newBand == null)
            return new Response("Ошибка данных", false);

        boolean dbOk = databaseManager.updateBand(id, newBand, ownerLogin);
        if (!dbOk)
            return new Response("Не найдено или нет прав на обновление id=" + id, false);

        collectionManager.updateById(id, newBand);
        return new Response("Обновлено id=" + id, true);
    }
}
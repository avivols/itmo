package common.commands;

import common.model.MusicBand;
import server.CollectionManager;
import server.DatabaseManager;
import java.io.Serializable;

/**
 * command that removes and returns the first element owned by the user
 */
public class RemoveFirstCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;
    private transient DatabaseManager databaseManager;
    private transient String ownerLogin;

    public RemoveFirstCommand() { super("remove_first", "удалить первый элемент из коллекции"); }

    /**
     * constructor for the server
     * @param cm collection manager
     */
    public RemoveFirstCommand(CollectionManager cm) { this(); this.collectionManager = cm; }

    /**
     * injects collection manager for in-memory removal
     * @param cm collection manager
     */
    public void setCollectionManager(CollectionManager cm) { this.collectionManager = cm; }

    /**
     * injects database manager for persistent removal
     * @param dm database manager
     */
    public void setDatabaseManager(DatabaseManager dm) { this.databaseManager = dm; }

    /**
     * sets login of the requesting user for ownership check
     * @param login requester login
     */
    public void setOwnerLogin(String login) { this.ownerLogin = login; }

    /**
     * finds first band owned by user, deletes from db then removes from memory
     * @return removed band details or empty collection message
     */
    @Override
    public Response execute() {
        if (collectionManager == null || databaseManager == null)
            return new Response("Ошибка: зависимости не установлены", false);

        MusicBand band = collectionManager.peekFirst(ownerLogin);
        if (band == null)
            return new Response("Нет элементов, принадлежащих вам", false);

        boolean dbOk = databaseManager.deleteBand(band.getId(), ownerLogin);
        if (!dbOk)
            return new Response("Ошибка удаления из БД", false);

        collectionManager.removeById(band.getId(), ownerLogin);
        return new Response("Удалён первый элемент: " + band, true);
    }
}
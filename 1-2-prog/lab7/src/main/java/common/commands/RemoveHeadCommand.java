package common.commands;

import common.model.MusicBand;
import server.CollectionManager;
import server.DatabaseManager;
import java.io.Serializable;

/**
 * command that displays and removes the head element owned by the user
 */
public class RemoveHeadCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;
    private transient DatabaseManager databaseManager;
    private transient String ownerLogin;

    public RemoveHeadCommand() { super("remove_head", "вывести первый элемент коллекции и удалить его"); }

    /**
     * constructor for the server
     * @param cm collection manager
     */
    public RemoveHeadCommand(CollectionManager cm) { this(); this.collectionManager = cm; }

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
     * finds head element owned by user, deletes from db then removes from memory
     * @return removed band info or empty collection message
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
        return new Response(band.toString(), true);
    }
}
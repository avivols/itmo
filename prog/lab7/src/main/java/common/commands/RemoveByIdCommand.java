package common.commands;

import server.CollectionManager;
import server.DatabaseManager;
import java.io.Serializable;

/**
 * command that removes a band from collection by id
 * only the owner can remove their own bands
 */
public class RemoveByIdCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;
    private transient DatabaseManager databaseManager;
    private transient String ownerLogin;
    private int id;

    public RemoveByIdCommand() { super("remove_by_id", "удалить по id"); }

    /**
     * constructor for the client
     * @param id band id to remove
     */
    public RemoveByIdCommand(int id) { this(); this.id = id; }

    /**
     * constructor for the server
     * @param cm collection manager
     */
    public RemoveByIdCommand(CollectionManager cm) { this(); this.collectionManager = cm; }

    /**
     * injects collection manager for execution
     * @param cm collection manager
     */
    public void setCollectionManager(CollectionManager cm) { this.collectionManager = cm; }

    /**
     * injects database manager for persistent deletion
     * @param dm database manager
     */
    public void setDatabaseManager(DatabaseManager dm) { this.databaseManager = dm; }

    /**
     * sets login of the requesting user for ownership check
     * @param login requester login
     */
    public void setOwnerLogin(String login) { this.ownerLogin = login; }

    /** @return id of band to remove */
    public int getId() { return id; }

    /**
     * deletes from db first, then removes from memory if successful
     * @return success response or not found / permission error
     */
    @Override
    public Response execute() {
        if (collectionManager == null || databaseManager == null)
            return new Response("Ошибка: зависимости не установлены", false);

        boolean dbOk = databaseManager.deleteBand(id, ownerLogin);
        if (!dbOk)
            return new Response("Не найдено или нет прав на удаление id=" + id, false);

        collectionManager.removeById(id, ownerLogin);
        return new Response("Удалено id=" + id, true);
    }
}
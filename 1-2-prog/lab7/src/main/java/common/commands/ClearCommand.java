package common.commands;

import server.CollectionManager;
import server.DatabaseManager;
import java.io.Serializable;

/**
 * command that removes all elements owned by the requesting user
 */
public class ClearCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;
    private transient DatabaseManager databaseManager;
    private transient String ownerLogin;

    public ClearCommand() { super("clear", "очистить коллекцию"); }

    /**
     * constructor for the server
     * @param cm collection manager
     */
    public ClearCommand(CollectionManager cm) { this(); this.collectionManager = cm; }

    /**
     * injects collection manager for in-memory clear
     * @param cm collection manager
     */
    public void setCollectionManager(CollectionManager cm) { this.collectionManager = cm; }

    /**
     * injects database manager for persistent clear
     * @param dm database manager
     */
    public void setDatabaseManager(DatabaseManager dm) { this.databaseManager = dm; }

    /**
     * sets login of the requesting user
     * @param login owner login
     */
    public void setOwnerLogin(String login) { this.ownerLogin = login; }

    /**
     * deletes all bands owned by user from db, then clears from memory
     * @return success confirmation message
     */
    @Override
    public Response execute() {
        if (collectionManager == null || databaseManager == null)
            return new Response("Ошибка: зависимости не установлены", false);

        databaseManager.clearByOwner(ownerLogin);
        collectionManager.clearByOwner(ownerLogin);
        return new Response("Ваши элементы удалены из коллекции", true);
    }
}
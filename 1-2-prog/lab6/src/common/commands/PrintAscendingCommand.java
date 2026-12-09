package common.commands;
import common.model.MusicBand;
import server.CollectionManager;
import java.io.Serializable;
import java.util.List;

/**
 * command that outputs collection elements sorted by name ascending
 */
public class PrintAscendingCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;

    public PrintAscendingCommand() {
        super("print_ascending", "вывести элементы коллекции в порядке возрастания имени");
    }

    public PrintAscendingCommand(CollectionManager collectionManager) {
        super("print_ascending", "вывести элементы коллекции в порядке возрастания имени");
        this.collectionManager = collectionManager;
    }
    /** injects collection manager for server-side execution */
    public void setCollectionManager(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * retrieves sorted list and formats as response string
     * @return alphabetically sorted bands or empty collection message
     */
    @Override
    public Response execute() {
        if (collectionManager == null) return new Response("Ошибка: CollectionManager не установлен", false);
        List<MusicBand> result = collectionManager.getSortedAscending();
        return new Response(result.isEmpty() ? "Коллекция пуста" : result.toString(), true);
    }
}
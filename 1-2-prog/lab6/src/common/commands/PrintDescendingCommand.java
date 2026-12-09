package common.commands;
import common.model.MusicBand;
import server.CollectionManager;
import java.io.Serializable;
import java.util.List;

/**
 * command that outputs collection elements sorted by name descending
 */
public class PrintDescendingCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;

    public PrintDescendingCommand() {
        super("print_descending", "вывести элементы коллекции в порядке убывания имени");
    }

    public PrintDescendingCommand(CollectionManager collectionManager) {
        super("print_descending", "вывести элементы коллекции в порядке убывания имени");
        this.collectionManager = collectionManager;
    }

    /** injects collection manager for server-side execution */
    public void setCollectionManager(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * retrieves reverse-sorted list and formats as response string
     * @return reverse-alphabetically sorted bands or empty collection message
     */
    @Override
    public Response execute() {
        if (collectionManager == null) return new Response("Ошибка: CollectionManager не установлен", false);
        List<MusicBand> result = collectionManager.getSortedDescending();
        return new Response(result.isEmpty() ? "Коллекция пуста" : result.toString(), true);
    }
}
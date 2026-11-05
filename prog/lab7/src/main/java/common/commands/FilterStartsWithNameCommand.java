package common.commands;
import common.model.MusicBand;
import server.CollectionManager;
import java.io.Serializable;
import java.util.List;

/**
 * command that filters bands whose name starts with given prefix
 * results sorted alphabetically
 */
public class FilterStartsWithNameCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient CollectionManager collectionManager;
    private String prefix;

    public FilterStartsWithNameCommand() { super("filter_starts_with_name", "фильтр по началу имени"); }
    public FilterStartsWithNameCommand(String prefix) { this(); this.prefix = prefix; }
    public FilterStartsWithNameCommand(CollectionManager cm) { this(); this.collectionManager = cm; }

    /** inject collection manager fo rexecution */
    public void setCollectionManager(CollectionManager cm) { this.collectionManager = cm; }

    /**
     * executes the command
     * @return list of matching bands or empty result message
     */
    @Override
    public Response execute() {
        if (collectionManager == null || prefix == null) return new Response("Ошибка данных", false);
        List<MusicBand> res = collectionManager.filterStartsWithName(prefix);
        return new Response(res.isEmpty() ? "Не найдено" : res.toString(), true);
    }
}
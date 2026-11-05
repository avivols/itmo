package commands;

import managers.CollectionManager;
import model.MusicBand;
import util.Console;

/**
 * command to filter by name prefix
 */
public class FilterSWNameCommand extends AbstractCommand {
    public FilterSWNameCommand(CollectionManager manager) {
        super("filter_starts_with_name", "фильтр по началу имени", manager);
    }

    @Override
    public void execute(String[] args) {
        if (args.length < 1 || args[0].trim().isEmpty()) {
            Console.printError("Укажите подстроку для поиска");
            return;
        }
        String prefix = args[0].trim();
        boolean found = false;
        for (MusicBand band : manager.getCollection()) {
            if (band.getName().startsWith(prefix)) {
                Console.println(band.toString());
                found = true;
            }
        }
        if (!found) {
            Console.println("Элементы не найдены");
        }
    }
}
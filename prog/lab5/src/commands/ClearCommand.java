package commands;

import managers.CollectionManager;
import util.Console;

/**
 * command to clear collection
 */
public class ClearCommand extends AbstractCommand {
    public ClearCommand(CollectionManager manager) {
        super("clear", "очистить коллекцию", manager);
    }

    @Override
    public void execute(String[] args) {
        manager.clear();
        Console.println("Коллекция очищена");
    }
}
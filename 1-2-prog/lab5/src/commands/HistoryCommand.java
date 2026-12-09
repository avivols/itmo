package commands;

import managers.CollectionManager;
import util.CommandHistory;

/**
 * command to show command history
 */
public class HistoryCommand extends AbstractCommand {
    private final CommandHistory history;

    public HistoryCommand(CollectionManager manager, CommandHistory history) {
        super("history", "вывести последние 8 команд", manager);
        this.history = history;
    }

    @Override
    public void execute(String[] args) {
        history.print();
    }
}
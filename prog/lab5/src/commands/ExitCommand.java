package commands;

import managers.CollectionManager;
import util.Console;

/**
 * command to exit the program
 */
public class ExitCommand extends AbstractCommand {
    public ExitCommand(CollectionManager manager) {
        super("exit", "завершить программу", manager);
    }

    @Override
    public void execute(String[] args) {
        Console.println("Завершение работы");
    }
}
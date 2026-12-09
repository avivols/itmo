package commands;

import exceptions.CollectionIsEmptyException;
import managers.CollectionManager;
import util.Console;

/**
 * command to remove first element
 */
public class RemoveFirstCommand extends AbstractCommand {
    public RemoveFirstCommand(CollectionManager manager) {
        super("remove_first", "удалить первый элемент", manager);
    }

    @Override
    public void execute(String[] args) {
        if (manager.isEmpty()) {
            Console.println("Коллекция пуста");
            return;
        }
        manager.pollFirst();
        Console.println("Первый элемент удалён");
    }
}
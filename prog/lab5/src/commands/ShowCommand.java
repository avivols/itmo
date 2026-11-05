package commands;

import managers.CollectionManager;
import util.Console;

/**
 * command to sow all the elements
 */
public class ShowCommand extends AbstractCommand{
    public ShowCommand(CollectionManager manager){
        super("show", "вывести все элементы коллекции в строковом представлении", manager);
    }

    @Override
    public void execute(String[] args) {
        if (manager.isEmpty()) {
            Console.println("Коллекция пуста");
            return;
        }
        manager.getCollection().forEach(Console::println);
    }
}

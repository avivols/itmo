package commands;

import managers.CollectionManager;
import model.MusicBand;
import util.Console;

/**
 * command to show and remove first element
 */
public class RemoveHeadCommand extends AbstractCommand {
    public RemoveHeadCommand(CollectionManager manager) {
        super("remove_head", "вывести и удалить первый элемент", manager);
    }

    @Override
    public void execute(String[] args) {
        MusicBand head = manager.pollFirst();
        if (head != null) {
            Console.println("Удалён: " + head);
        } else {
            Console.println("Коллекция пуста");
        }
    }
}
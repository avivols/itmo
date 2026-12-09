package commands;

import managers.CollectionManager;
import model.MusicBand;
import util.Console;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * command to print elements in ascending order
 */
public class PrintAscendingCommand extends AbstractCommand {
    public PrintAscendingCommand(CollectionManager manager) {
        super("print_ascending", "вывод по возрастанию", manager);
    }

    @Override
    public void execute(String[] args) {
        if (manager.isEmpty()) {
            Console.println("Коллекция пуста");
            return;
        }
        List<MusicBand> list = new ArrayList<>(manager.getCollection());
        Collections.sort(list);
        list.forEach(Console::println);
    }
}
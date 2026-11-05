package commands;

import managers.CollectionManager;
import model.MusicBand;
import util.Console;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * command to print elements in descending order
 */
public class PrintDescendingCommand extends AbstractCommand {
    public PrintDescendingCommand(CollectionManager manager) {
        super("print_descending", "вывод по убыванию", manager);
    }

    @Override
    public void execute(String[] args) {
        if (manager.isEmpty()) {
            Console.println("Коллекция пуста");
            return;
        }
        List<MusicBand> list = new ArrayList<>(manager.getCollection());
        list.sort(Collections.reverseOrder());
        list.forEach(Console::println);
    }
}
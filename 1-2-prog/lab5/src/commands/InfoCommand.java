package commands;

import managers.CollectionManager;
import util.Console;

/**
 * command to display collection info
 */
public class InfoCommand extends AbstractCommand{

    public InfoCommand(CollectionManager manager) {
        super("info", "вывести информацию о коллекции", manager);
    }

    @Override
    public void execute(String[] args){
        Console.println(manager.getInfo());
    }
}

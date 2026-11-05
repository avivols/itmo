package commands;

import managers.CollectionManager;
import util.Console;

/**
 * command to save collection to file
 */
public class SaveCommand extends AbstractCommand {
    public SaveCommand(CollectionManager manager) {
        super("save", "сохранить коллекцию в файл", manager);
    }

    @Override
    public void execute(String[] args) {
        manager.saveToFile();
    }
}
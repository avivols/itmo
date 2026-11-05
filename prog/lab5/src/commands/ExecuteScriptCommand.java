package commands;

import managers.CollectionManager;
import managers.CommandManager;
import util.Console;

/**
 * command to execute script from file
 */
public class ExecuteScriptCommand extends AbstractCommand {
    private final CommandManager commandManager;

    public ExecuteScriptCommand(CollectionManager manager, CommandManager commandManager) {
        super("execute_script", "выполнить скрипт из файла", manager);
        this.commandManager = commandManager;
    }

    @Override
    public void execute(String[] args) {
        if (args.length < 1 || args[0].trim().isEmpty()) {
            Console.printError("Укажите имя файла скрипта");
            return;
        }
        commandManager.scriptMode(args[0].trim());
    }
}
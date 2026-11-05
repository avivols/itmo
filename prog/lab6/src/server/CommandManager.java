package server;

import common.commands.*;
import common.util.Console;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/**
 * command manager
 * registers all available commands and manage their execution
 */
public class CommandManager {
    private final CollectionManager collectionManager;
    private final Map<String, Command> commands;

    private static final Logger logger = Logger.getLogger("CommandManager");

    /**
     * creates command manager and registers commands
     * @param collectionManager link or collection manager
     * @param history history
     */
    public CommandManager(CollectionManager collectionManager, List<String> history) {
        this.collectionManager = collectionManager;
        this.commands = new HashMap<>();
        registerCommands();
    }

    private void registerCommands() {
        commands.put("help", new HelpCommand());
        commands.put("info", new InfoCommand(collectionManager));
        commands.put("show", new ShowCommand(collectionManager));
        commands.put("add", new AddCommand(collectionManager));
        commands.put("update", new UpdateByIdCommand(collectionManager));
        commands.put("remove_by_id", new RemoveByIdCommand(collectionManager));
        commands.put("clear", new ClearCommand(collectionManager));
        commands.put("save", new SaveCommand(collectionManager));
        commands.put("exit", new ExitCommand());
        commands.put("remove_first", new RemoveFirstCommand(collectionManager));
        commands.put("remove_head", new RemoveHeadCommand(collectionManager));
        commands.put("history", new HistoryCommand());
        commands.put("filter_starts_with_name", new FilterStartsWithNameCommand(collectionManager));
        commands.put("print_ascending", new PrintAscendingCommand(collectionManager));
        commands.put("print_descending", new PrintDescendingCommand(collectionManager));
        commands.put("execute_script", new ExecuteScriptCommand());

        ((HelpCommand) commands.get("help")).setCommands(commands);
    }

    /**
     * handles the incoming command from client
     * injects the CollectionManager and starts execution
     * @param command command for execution
     * @return execution result
     */
    public Response handle(Command command) {
        if (command == null) {
            return new Response("Команда не распознана", false);
        }

        String cmdName = command.getName();

        if (!commands.containsKey(cmdName)) {
            return new Response("Неизвестная команда: " + cmdName, false);
        }

        injectCollectionManager(command);

        if (command instanceof HelpCommand) {
            ((HelpCommand) command).setCommands(commands);
        }

        try {
            return command.execute();
        } catch (Exception e) {
            Console.printError("Ошибка выполнения команды: " + e.getMessage());
            return new Response("Ошибка: " + e.getMessage(), false);
        }
    }

    /**
     * injects link to collection manager into commands,
     * which require access to collection data
     * @param command command
     */
    private void injectCollectionManager(Command command) {
        if (command instanceof AddCommand) ((AddCommand) command).setCollectionManager(collectionManager);
        if (command instanceof UpdateByIdCommand) ((UpdateByIdCommand) command).setCollectionManager(collectionManager);
        if (command instanceof RemoveByIdCommand) ((RemoveByIdCommand) command).setCollectionManager(collectionManager);
        if (command instanceof ClearCommand) ((ClearCommand) command).setCollectionManager(collectionManager);
        if (command instanceof SaveCommand) ((SaveCommand) command).setCollectionManager(collectionManager);
        if (command instanceof RemoveFirstCommand) ((RemoveFirstCommand) command).setCollectionManager(collectionManager);
        if (command instanceof RemoveHeadCommand) ((RemoveHeadCommand) command).setCollectionManager(collectionManager);
        if (command instanceof FilterStartsWithNameCommand) ((FilterStartsWithNameCommand) command).setCollectionManager(collectionManager);
        if (command instanceof PrintAscendingCommand) ((PrintAscendingCommand) command).setCollectionManager(collectionManager);
        if (command instanceof PrintDescendingCommand) ((PrintDescendingCommand) command).setCollectionManager(collectionManager);
        if (command instanceof InfoCommand) ((InfoCommand) command).setCollectionManager(collectionManager);
        if (command instanceof ShowCommand) ((ShowCommand) command).setCollectionManager(collectionManager);
    }

    public Map<String, Command> getCommands() {
        return commands;
    }
}
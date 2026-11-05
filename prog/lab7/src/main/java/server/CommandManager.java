package server;

import common.commands.*;
import common.util.Console;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

/**
 * command manager
 * registers all available commands, handles auth check and execution
 */
public class CommandManager {
    private final CollectionManager collectionManager;
    private final DatabaseManager databaseManager;
    private final UserManager userManager;
    private final Map<String, Command> commands = new HashMap<>();

    private static final Logger logger = Logger.getLogger("CommandManager");

    /**
     * creates command manager and registers commands
     * @param collectionManager in-memory collection manager
     * @param databaseManager database manager for persistent operations
     * @param userManager user auth manager
     */
    public CommandManager(CollectionManager collectionManager,
                          DatabaseManager databaseManager,
                          UserManager userManager) {
        this.collectionManager = collectionManager;
        this.databaseManager = databaseManager;
        this.userManager = userManager;
        registerCommands();
    }

    /**
     * registers all available commands into the commands map
     */
    private void registerCommands() {
        commands.put("help", new HelpCommand());
        commands.put("info", new InfoCommand(collectionManager));
        commands.put("show", new ShowCommand(collectionManager));
        commands.put("add", new AddCommand(collectionManager));
        commands.put("update", new UpdateByIdCommand(collectionManager));
        commands.put("remove_by_id", new RemoveByIdCommand(collectionManager));
        commands.put("clear", new ClearCommand(collectionManager));
        commands.put("exit", new ExitCommand());
        commands.put("remove_first", new RemoveFirstCommand(collectionManager));
        commands.put("remove_head", new RemoveHeadCommand(collectionManager));
        commands.put("history", new HistoryCommand());
        commands.put("filter_starts_with_name", new FilterStartsWithNameCommand(collectionManager));
        commands.put("print_ascending", new PrintAscendingCommand(collectionManager));
        commands.put("print_descending", new PrintDescendingCommand(collectionManager));
        commands.put("execute_script", new ExecuteScriptCommand());
        commands.put("register", new RegisterCommand(userManager));

        ((HelpCommand) commands.get("help")).setCommands(commands);
    }

    /**
     * handles incoming request: checks auth, injects dependencies, executes command
     * @param request full request with credentials and command
     * @return execution result
     */
    public Response handle(Request request) {
        String login = request.getUsername();
        String password = request.getPassword();
        Command command = request.getCommand();

        if (command == null) {
            return new Response("Команда не распознана", false);
        }

        String cmdName = command.getName();

        if (!commands.containsKey(cmdName)) {
            return new Response("Неизвестная команда: " + cmdName, false);
        }


        if (!cmdName.equals("register")) {
            if (!userManager.authenticate(login, password)) {
                return new Response("Ошибка авторизации. Проверьте логин и пароль.", false);
            }
        }

        if (cmdName.equals("register")) {
            boolean ok = userManager.register(login, password);
            return new Response(
                    ok ? "Регистрация успешна. Добро пожаловать, " + login + "!"
                            : "Логин '" + login + "' уже занят",
                    ok
            );
        }

        injectDependencies(command, login);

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
     * injects collection manager, database manager and owner login into commands that need them
     * @param command command to inject into
     * @param login login of the requesting user
     */
    private void injectDependencies(Command command, String login) {
        if (command instanceof AddCommand c) {
            c.setCollectionManager(collectionManager);
            c.setDatabaseManager(databaseManager);
            c.setOwnerLogin(login);
        }
        if (command instanceof UpdateByIdCommand c) {
            c.setCollectionManager(collectionManager);
            c.setDatabaseManager(databaseManager);
            c.setOwnerLogin(login);
        }
        if (command instanceof RemoveByIdCommand c) {
            c.setCollectionManager(collectionManager);
            c.setDatabaseManager(databaseManager);
            c.setOwnerLogin(login);
        }
        if (command instanceof ClearCommand c) {
            c.setCollectionManager(collectionManager);
            c.setDatabaseManager(databaseManager);
            c.setOwnerLogin(login);
        }
        if (command instanceof RemoveFirstCommand c) {
            c.setCollectionManager(collectionManager);
            c.setDatabaseManager(databaseManager);
            c.setOwnerLogin(login);
        }
        if (command instanceof RemoveHeadCommand c) {
            c.setCollectionManager(collectionManager);
            c.setDatabaseManager(databaseManager);
            c.setOwnerLogin(login);
        }
        if (command instanceof FilterStartsWithNameCommand c) c.setCollectionManager(collectionManager);
        if (command instanceof PrintAscendingCommand c) c.setCollectionManager(collectionManager);
        if (command instanceof PrintDescendingCommand c) c.setCollectionManager(collectionManager);
        if (command instanceof InfoCommand c) c.setCollectionManager(collectionManager);
        if (command instanceof ShowCommand c) c.setCollectionManager(collectionManager);
    }

    /** @return map of registered commands */
    public Map<String, Command> getCommands() {
        return commands;
    }
}
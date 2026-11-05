package managers;

import commands.*;
import util.CommandHistory;
import util.Console;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Manager for commands
 * handles interactive mode and script mode
 */
public class CommandManager {
    private final CollectionManager manager;
    private final CommandHistory history = new CommandHistory();
    private final List<String> scriptStack = new ArrayList<>();
    private final Map<String, CommandsInterface> commands = new HashMap<>();

    /**
     * @param manager the CollectionManager instance
     */
    public CommandManager(CollectionManager manager) {
        this.manager = manager;
        registerCommands();
    }

    /**
     * registers all available commands
     */
    private void registerCommands() {
        commands.put("help", new HelpCommand(manager, this));
        commands.put("info", new InfoCommand(manager));
        commands.put("show", new ShowCommand(manager));
        commands.put("add", new AddCommand(manager));
        commands.put("update", new UpdateByIDCommand(manager));
        commands.put("remove_by_id", new RemoveByIDCommand(manager));
        commands.put("clear", new ClearCommand(manager));
        commands.put("save", new SaveCommand(manager));
        commands.put("exit", new ExitCommand(manager));
        commands.put("remove_first", new RemoveFirstCommand(manager));
        commands.put("remove_head", new RemoveHeadCommand(manager));
        commands.put("history", new HistoryCommand(manager, history));
        commands.put("filter_starts_with_name", new FilterSWNameCommand(manager));
        commands.put("print_ascending", new PrintAscendingCommand(manager));
        commands.put("print_descending", new PrintDescendingCommand(manager));
        commands.put("execute_script", new ExecuteScriptCommand(manager, this));
    }

    /**
     * runs in interactive mode
     */
    public void run() {
        Console.println("MusicBand Manager запущен. Введите 'help', чтобы получить справку.");
        interactiveMode();
        Console.println("Программа завершена.");
    }

    /**
     * reads commands from console
     */
    public void interactiveMode() {
        String[] userCommand;
        try {
            do {
                Console.print(Console.PS1);
                Scanner scanner = manager.getInputReader().getScanner();
                String line = scanner.nextLine().trim();
                userCommand = line.split(" ", 2);
                String[] args = userCommand.length > 1 ? userCommand[1].trim().split(" ") : new String[0];
                if (userCommand[0].isEmpty()) continue;
                history.add(userCommand[0]);
                executeCommand(userCommand[0], args);
            } while (!userCommand[0].equals("exit"));
        } catch (Exception e) {
            Console.printError(e.getMessage());
        }
    }

    /**
     * reads commands from file
     * @param argument the script file name
     * @return 0 if success, 1 if error
     */
    public int scriptMode(String argument) {
        scriptStack.add(argument);
        Scanner tmpScanner = null;
        try (Scanner scriptScanner = new Scanner(new File(argument))) {
            if (!scriptScanner.hasNext()) throw new java.util.NoSuchElementException();
            tmpScanner = manager.getInputReader().getScanner();
            manager.getInputReader().setScanner(scriptScanner);

            while (scriptScanner.hasNextLine()) {
                String line = scriptScanner.nextLine().trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                Console.println(Console.PS1 + line);

                String[] parts = line.split("\\s+", 2);
                String cmdName = parts[0];
                String[] args = parts.length > 1 ? parts[1].trim().split("\\s+") : new String[0];

                if (cmdName.equals("execute_script")) {
                    for (String script : scriptStack) {
                        if (args.length > 0 && args[0].equals(script)) {
                            throw new exceptions.ScriptRecursionException();
                        }
                    }
                }
                executeCommand(cmdName, args);
                if (cmdName.equals("exit")) break;
            }
            return 0;

        } catch (FileNotFoundException e) {
            Console.printError("Файл не найден!");
        } catch (java.util.NoSuchElementException e) {
            Console.printError("Файл пуст!");
        } catch (exceptions.ScriptRecursionException e) {
            Console.printError("Скрипт не может быть бесконечно рекурсивным!");
        } catch (Exception e) {
            Console.printError(e.getMessage());
        } finally {
            if (tmpScanner != null) {
                manager.getInputReader().setScanner(tmpScanner);
            }
            scriptStack.remove(scriptStack.size() - 1);
        }
        return 1;
    }

    /**
     * executes a command by name
     * @param name command name
     * @param args command arguments
     */
    private void executeCommand(String name, String[] args) {
        CommandsInterface command = commands.get(name);
        if (command == null) {
            Console.printError("Неизвестная команда: " + name);
            return;
        }
        try {
            command.execute(args);
        } catch (Exception e) {
            Console.printError("Ошибка выполнения команды: " + e.getMessage());
        }
    }

    public Map<String, CommandsInterface> getCommands(){
        return commands;
    }

    /**
     * @return the CommandHistory
     */
    public CommandHistory getHistory() {
        return history;
    }
}
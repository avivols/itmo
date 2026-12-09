package client;

import common.util.Console;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;

/**
 * manages local command history with file persistence
 * keeps only the last 8 commands
 */
public class HistoryManager {
    private static final String HISTORY_FILE = "history.txt";
    private static final int MAX_SIZE = 8;
    private final List<String> history = new LinkedList<>();

    /**
     * initializes the manager and loads existing history
     */
    public HistoryManager() {
        load();
    }

    /**
     * reads commands from history file and fills the list
     * skips empty lines and processes the missing file correctly
     */
    private void load() {
        try {
            if (Files.exists(Paths.get(HISTORY_FILE))) {
                List<String> lines = Files.readAllLines(Paths.get(HISTORY_FILE));
                for (String line : lines) {
                    String cmd = line.trim();
                    if (!cmd.isEmpty()) {
                        history.add(cmd);
                    }
                }
            }
        } catch (IOException e) {
            history.clear();
        }
        while (history.size() > MAX_SIZE) {
            history.remove(0);
        }
    }

    /**
     * adds a new command to history
     * @param cmdName name of the executed command
     */
    public void addCommand(String cmdName) {

        history.add(cmdName);
        if (history.size() > MAX_SIZE) {
            history.remove(0);
        }
        save();
    }

    /**
     * writes current history list to file
     */
    private void save() {
        try {
            Files.write(Paths.get(HISTORY_FILE), history);
        } catch (IOException e) {
            Console.printError("Не удалось сохранить историю: " + e.getMessage());
        }
    }

    /**
     * prints formatted history to console with numbered entries
     */
    public void print() {
        if (history.isEmpty()) {
            Console.println("История команд пуста");
        } else {
            Console.println("Последние " + history.size() + " команд:");
            int counter = 1;
            for (String cmd : history) {
                Console.println(String.format("  %d. %s", counter++, cmd));
            }
        }
    }
}
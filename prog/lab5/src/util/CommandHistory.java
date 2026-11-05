package util;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Stores the history of the last 8 commands without arguments
 */
public class CommandHistory {
    private final Queue<String> history = new LinkedList<>();
    private static final int MAX_SIZE = 8;

    /**
     * Adds a command to history
     * @param command the full command string
     */
    public void add(String command) {
        if (command == null || command.trim().isEmpty()) return;
        String cmdName = command.trim().split("\\s+")[0];
        if (history.size() >= MAX_SIZE) {
            history.poll();
        }
        history.offer(cmdName);
    }

    /**
     * @return the queue of command names
     */
    public Queue<String> getHistory() {
        return history;
    }

    /**
     * Prints the command history to console.
     */
    public void print() {
        if (history.isEmpty()) {
            Console.println("История команд пуста");
            return;
        }
        Console.println("Последние команды:");
        for (String cmd : history) {
            Console.println("  " + cmd);
        }
    }
}
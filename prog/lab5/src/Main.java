import managers.CollectionManager;
import managers.CommandManager;
import util.InputReader;

import java.util.Scanner;

/**
 * the entry point to the app
 */
public class Main {
    public static void main(String[] args) {
        String fileName = System.getenv("FILE_NAME");
        if (fileName == null) {
            util.Console.printError("FILE_NAME не задана!");
            return;
        }

        try {
            Scanner scanner = new Scanner(System.in);
            InputReader inputReader = new InputReader(scanner);
            CollectionManager manager = new CollectionManager(fileName, inputReader);
            CommandManager commandManager = new CommandManager(manager);
            commandManager.run();
        } catch (Exception e) {
            util.Console.printError("Ошибка запуска: " + e.getMessage());
        }
    }
}
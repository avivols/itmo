package server;

import common.util.Console;
import java.util.Scanner;

/**
 * Читает команды из консоли сервера в отдельном потоке.
 * Поддерживает: save, exit, help, info
 */
public class ServerConsoleReader implements Runnable {
    private final CollectionManager collectionManager;
    private final Runnable shutdownCallback;

    public ServerConsoleReader(CollectionManager cm, Runnable shutdownCallback) {
        this.collectionManager = cm;
        this.shutdownCallback = shutdownCallback;
    }

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("[SERVER] Консоль сервера активна. Введите 'help' для списка команд.");

        while (scanner.hasNextLine()) {
            String cmd = scanner.nextLine().trim().toLowerCase();
            switch (cmd) {
                case "save" -> {
                    try {
                        collectionManager.saveToFile();
                        System.out.println("[SERVER] Коллекция сохранена в файл.");
                    } catch (Exception e) {
                        System.err.println("[SERVER] Ошибка сохранения: " + e.getMessage());
                    }
                }
                case "exit" -> {
                    System.out.println("[SERVER] Завершение работы сервера...");
                    collectionManager.saveToFile();
                    shutdownCallback.run();
                    return;
                }
                case "help" ->
                        System.out.println("[SERVER] Доступные команды: save, exit, help, info");
                case "info" ->
                        System.out.println("[SERVER] Элементов в коллекции: " + collectionManager.size());
                case "" -> {}
                default ->
                        System.out.println("[SERVER] Неизвестная команда: '" + cmd + "'");
            }
        }
    }
}
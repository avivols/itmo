package server;

import java.util.Scanner;

/**
 * reads server console commands in a separate thread
 */
public class ServerConsoleReader implements Runnable {
    private final CollectionManager collectionManager;
    private final Runnable shutdownCallback;

    /**
     * creates console reader
     * @param cm collection manager for info queries
     * @param shutdownCallback called when exit command is received
     */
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
                case "exit" -> {
                    System.out.println("[SERVER] Завершение работы сервера...");
                    shutdownCallback.run();
                    return;
                }
                case "help" ->
                        System.out.println("[SERVER] Доступные команды: exit, help, info");
                case "info" ->
                        System.out.println("[SERVER] Элементов в коллекции: " + collectionManager.size());
                case "" -> {}
                default ->
                        System.out.println("[SERVER] Неизвестная команда: '" + cmd + "'");
            }
        }
    }
}
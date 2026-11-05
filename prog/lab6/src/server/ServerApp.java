package server;

import common.commands.Request;
import common.commands.Response;
import common.util.Console;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 * main server app entry point
 * initializes components, starts udp listener, and processes client
 */
public class ServerApp {
    private static final int PORT = 2345;
    private static final String FILE_NAME = "bands.json";

    private static final Logger logger = Logger.getLogger("ServerApp");

    private static volatile boolean isRunning = true;

    /** app's entry point */
    public static void main(String[] args) {
        logger.info("ЗАПУСК СЕРВЕРНОГО ПРИЛОЖЕНИЯ ");

        try {
            CollectionManager collectionManager = new CollectionManager(FILE_NAME);
            List<String> history = new ArrayList<>();
            CommandManager commandManager = new CommandManager(collectionManager, history);
            ServerNetworkManager networkManager = new ServerNetworkManager(PORT);

            logger.info("Сервер запущен на порту " + PORT);

            Thread consoleThread = new Thread(
                    new ServerConsoleReader(collectionManager, () -> isRunning = false),
                    "ServerConsole"
            );
            consoleThread.setDaemon(true);
            consoleThread.start();

            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                logger.info("Получен сигнал завершения работы. Сохранение коллекции...");
                collectionManager.saveToFile();
            }));


            while (isRunning) {
                try {
                    Request request = networkManager.receive();

                    if (request == null) {
                        Thread.sleep(100);
                        continue;
                    }

                    logger.info("Получен запрос от " + request.getClientAddress() + ": " + request.getCommandName());

                    Response response = commandManager.handle(request.getCommand());

                    logger.info("Отправка ответа клиенту " + request.getClientAddress() + ": " + response.getMessage());

                    networkManager.send(response, request.getClientAddress());

                } catch (InterruptedException e) {
                    logger.warning("Поток сервера был прерван: " + e.getMessage());
                    Thread.currentThread().interrupt();
                }
            }

            logger.info("Сервер остановлен корректно.");

        } catch (Exception e) {
            logger.warning("Ошибка работы сервера: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void requestShutdown() {
        isRunning = false;
    }
}
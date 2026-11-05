package server;

import common.commands.Request;
import common.commands.Response;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;
import java.util.logging.Logger;

/**
 * main server app entry point
 */
public class ServerApp{
    private static final int PORT = 2345;
    private static final int THREAD_POOL_SIZE = 4;
    private static final Logger logger = Logger.getLogger("ServerApp");
    private static volatile boolean isRunning = true;

    public static void main(String[] args){
        logger.info("ЗАПУСК СЕРВЕРНОГО ПРИЛОЖЕНИЯ");

        try{
            String dbUser = System.getProperty("user.name");

            DatabaseManager databaseManager = new DatabaseManager(dbUser);
            databaseManager.initTables();

            UserManager userManager = new UserManager(dbUser);

            CollectionManager collectionManager = new CollectionManager();
            collectionManager.loadFromDatabase(databaseManager);
            logger.info("Коллекция загружена из БД: " + collectionManager.size() + "элементов");

            CommandManager commandManager = new CommandManager(
                    collectionManager, databaseManager, userManager
            );

            ServerNetworkManager networkManager = new ServerNetworkManager(PORT);
            logger.info("Сервер запущен на порту " + PORT);

            ForkJoinPool readerPool = new ForkJoinPool();
            ExecutorService handlerPool = Executors.newFixedThreadPool(THREAD_POOL_SIZE);
            ExecutorService senderPool = Executors.newFixedThreadPool(THREAD_POOL_SIZE);

            Thread consoleThread = new Thread(
                    new ServerConsoleReader(collectionManager, () -> isRunning = false),
                    "ServerConsole"
            );

            consoleThread.setDaemon(true);
            consoleThread.start();

            readerPool.submit(() -> {
                while (isRunning) {
                    try {
                        Request request = networkManager.receive();
                        if (request == null) {
                            Thread.sleep(10);
                            continue;
                        }

                        logger.info("Получен запрос от " + request.getClientAddress()
                        + ": " + request.getCommandName()
                        + " ["+request.getUsername()+"]");

                        handlerPool.submit(() -> {
                            Response response = commandManager.handle(request);

                            senderPool.submit(() -> {
                                try {
                                    networkManager.send(response, request.getClientAddress());
                                    logger.info("Ответ отправлен клиенту "+ request.getClientAddress() + ": " + response.getMessage());
                                } catch (Exception e) {
                                    logger.warning("Ошибка отправки: " + e.getMessage());
                                }
                            });
                        });
                    } catch (Exception e){
                        logger.warning("Ошибка чтения запроса: " + e.getMessage());
                    }
                }
            });

            while (isRunning) {Thread.sleep(100);}

            readerPool.shutdown();
            handlerPool.shutdown();
            senderPool.shutdown();
            logger.info("Севрер остановлен корректно.");

        } catch (Exception e){
            logger.severe("Ошибка: " +  e.getMessage());
            e.printStackTrace();
        }
    }

}
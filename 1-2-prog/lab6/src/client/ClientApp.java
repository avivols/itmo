package client;

import common.commands.*;
import common.model.MusicBand;
import common.util.Console;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketTimeoutException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class ClientApp {
    private static final String HOST = "localhost";
    private static final int PORT = 2345;
    private final HistoryManager historyManager = new HistoryManager();

    public static void main(String[] args) {
        Console.println("ЗАПУСК КЛИЕНТА");
        InetSocketAddress serverAddr = new InetSocketAddress(HOST, PORT);

        try (ClientNetworkManager networkManager = new ClientNetworkManager()) {
            InputReader inputReader = new InputReader(new Scanner(System.in));
            ClientApp client = new ClientApp();

            Console.println("Подключено к серверу " + HOST + ":" + PORT);
            Console.println("Введите 'help' для справки, 'exit' для выхода");

            while (true) {
                Console.print("$ ");
                String line = inputReader.getScanner().nextLine().trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split("\\s+", 2);
                String cmdName = parts[0];

                if (cmdName.equals("exit")) {
                    Console.println("Выход из клиента...");
                    break;
                }
                if (cmdName.equals("history")) {
                    client.historyManager.print();
                    continue;
                }
                if (cmdName.equals("execute_script")) {
                    if (parts.length < 2) {
                        Console.printError("Укажите имя файла скрипта");
                        continue;
                    }
                    client.historyManager.addCommand("execute_script");
                    client.executeScript(parts[1].trim(), networkManager, inputReader, serverAddr);
                    continue;
                }

                Command command = client.createCommand(cmdName, parts, inputReader);
                if (command == null) continue;

                Request request = new Request(command, "user");

                try {
                    Response response = networkManager.sendRequest(request, serverAddr);
                    Console.println(response.getMessage());
                    if (response.getData() != null) {
                        Console.println(response.getData().toString());
                    }
                    client.historyManager.addCommand(cmdName);
                } catch (SocketTimeoutException e) {
                    Console.printError("Сервер временно недоступен. Проверьте соединение и попробуйте позже.");
                } catch (ClassNotFoundException e) {
                    Console.printError("Ошибка десериализации ответа: класс не найден.");
                } catch (IOException e) {
                    Console.printError("Ошибка сети: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            Console.printError("Ошибка сети: " + e.getMessage());
        } catch (Exception e) {
            Console.printError("Неожиданная ошибка клиента: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private Command createCommand(String cmdName, String[] parts, InputReader inputReader) {
        try {
            switch (cmdName) {
                case "help": return new HelpCommand();
                case "info": return new InfoCommand();
                case "show": return new ShowCommand();
                case "clear": return new ClearCommand();
                case "remove_first": return new RemoveFirstCommand();
                case "remove_head": return new RemoveHeadCommand();
                case "print_ascending": return new PrintAscendingCommand();
                case "print_descending": return new PrintDescendingCommand();
                case "history": return new HistoryCommand();
                case "execute_script": return new ExecuteScriptCommand();

                case "add":
                    Console.println("Ввод данных новой музыкальной группы:");
                    return new AddCommand(inputReader.readMusicBand());

                case "update":
                    if (parts.length < 2) {
                        Console.printError("Укажите id элемента для обновления");
                        return null;
                    }
                    int idUpdate = Integer.parseInt(parts[1].trim());
                    Console.println("Ввод новых данных для id=" + idUpdate);
                    return new UpdateByIdCommand(idUpdate, inputReader.readMusicBand());

                case "remove_by_id":
                    if (parts.length < 2) {
                        Console.printError("Укажите id элемента для удаления");
                        return null;
                    }
                    return new RemoveByIdCommand(Integer.parseInt(parts[1].trim()));

                case "filter_starts_with_name":
                    if (parts.length < 2) {
                        Console.printError("Укажите подстроку для фильтрации");
                        return null;
                    }
                    return new FilterStartsWithNameCommand(parts[1].trim());

                default:
                    Console.printError("Неизвестная команда: \"" + cmdName + "\"");
                    return null;
            }
        } catch (Exception e) {
            Console.printError("Ошибка создания команды: " + e.getMessage());
            return null;
        }
    }

    private void executeScript(String filename, ClientNetworkManager networkManager, InputReader inputReader, InetSocketAddress serverAddr) {
        try {
            List<String> lines = Files.readAllLines(Paths.get(filename));
            Console.println("Выполнение скрипта: " + filename + " (" + lines.size() + " строк)");

            int executedCount = 0;
            for (String line : lines) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                String[] parts = line.split("\\s+", 2);
                String cmd = parts[0];

                if (cmd.equals("exit") || cmd.equals("execute_script")) {
                    Console.printError("Команда '" + cmd + "' запрещена внутри скриптов");
                    continue;
                }

                Command command = createCommand(cmd, parts, inputReader);
                if (command == null) continue;

                Request request = new Request(command, "user_script");
                try {
                    Response response = networkManager.sendRequest(request, serverAddr);
                    Console.println("[" + cmd + "] " + response.getMessage());
                    if (!response.isSuccess()) {
                        Console.printError("Скрипт прерван на команде: " + cmd);
                        break;
                    }
                    historyManager.addCommand(cmd);
                    executedCount++;
                } catch (SocketTimeoutException e) {
                    Console.printError("Сервер недоступен. Скрипт приостановлен.");
                    break;
                } catch (ClassNotFoundException | IOException e) {
                    Console.printError("Ошибка сети в скрипте: " + e.getMessage());
                    break;
                }
            }
            Console.println("Скрипт завершён. Выполнено команд: " + executedCount);
        } catch (IOException e) {
            Console.printError("Не удалось прочитать файл скрипта: " + e.getMessage());
        }
    }
}
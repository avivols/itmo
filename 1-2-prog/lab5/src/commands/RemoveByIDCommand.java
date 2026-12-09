package commands;

import exceptions.NotFoundException;
import managers.CollectionManager;
import util.Console;

/**
 * command to remove element by id
 */
public class RemoveByIDCommand extends AbstractCommand {
    public RemoveByIDCommand(CollectionManager manager) {
        super("remove_by_id", "удалить элемент по id", manager);
    }

    @Override
    public void execute(String[] args) {
        try {
            if (args.length < 1 || args[0].isEmpty()) {
                Console.printError("Формат: remove_by_id id");
                return;
            }
            int id = Integer.parseInt(args[0]);
            if (manager.removeById(id)) {
                Console.println("Удалено");
            } else {
                throw new NotFoundException("Элемент с id = " + id + " не найден");
            }
        } catch (NotFoundException e) {
            Console.printError(e.getMessage());
        } catch (NumberFormatException e) {
            Console.printError("Ошибка формата числа");
        } catch (Exception e) {
            Console.printError(e.getMessage());
        }
    }
}
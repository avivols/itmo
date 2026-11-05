package commands;

import exceptions.MustNotBeEmptyException;
import exceptions.NotInDeclaredLimitsException;
import exceptions.NotFoundException;
import managers.CollectionManager;
import model.MusicBand;
import util.Console;

/**
 * command to update element by id
 */
public class UpdateByIDCommand extends AbstractCommand {
    public UpdateByIDCommand(CollectionManager manager) {
        super("update", "обновить элемент по id", manager);
    }

    @Override
    public void execute(String[] args) {
        try {
            if (args.length < 1 || args[0].isEmpty()) {
                Console.printError("Формат: update id");
                return;
            }
            int id = Integer.parseInt(args[0]);
            MusicBand newBand = manager.getInputReader().readMusicBand();
            if (manager.update(id, newBand)) {
                Console.println("Обновлено");
            } else {
                throw new NotFoundException("Элемент с id=" + id + " не найден");
            }
        } catch (MustNotBeEmptyException e) {
            Console.printError(e.getMessage());
        } catch (NotInDeclaredLimitsException e) {
            Console.printError(e.getMessage());
        } catch (NotFoundException e) {
            Console.printError(e.getMessage());
        } catch (NumberFormatException e) {
            Console.printError("Ошибка формата числа");
        } catch (Exception e) {
            Console.printError(e.getMessage());
        }
    }
}
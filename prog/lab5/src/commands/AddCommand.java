package commands;

import exceptions.MustNotBeEmptyException;
import exceptions.NotInDeclaredLimitsException;
import managers.CollectionManager;
import model.MusicBand;
import util.Console;

/**
 * command to add a new element
 */
public class AddCommand extends AbstractCommand {
    public AddCommand(CollectionManager manager) {
        super("add", "добавить новый элемент в коллекцию", manager);
    }

    @Override
    public void execute(String[] args) {
        try {
            MusicBand band = manager.getInputReader().readMusicBand();
            if (manager.add(band)) {
                Console.println("Добавлено с id = " + band.getId());
            } else {
                Console.printError("Ошибка добавления");
            }
        } catch (MustNotBeEmptyException e) {
            Console.printError(e.getMessage());
        } catch (NotInDeclaredLimitsException e) {
            Console.printError(e.getMessage());
        } catch (Exception e) {
            Console.printError(e.getMessage());
        }
    }
}
package commands;

import managers.CollectionManager;
import managers.CommandManager;
import util.Console;

import java.util.Map;

/**
 * command to display help information
 */
public class HelpCommand extends AbstractCommand {
    public final CommandManager commandManager;

    public HelpCommand(CollectionManager manager, CommandManager commandManager){
        super("help", "вывести справку по доступным командам", manager);
        this.commandManager = commandManager;
    }

    @Override
    public void execute(String[] args){
        Console.println("Доступные команды: ");
        Map<String, CommandsInterface> commands = commandManager.getCommands();
        for (Map.Entry<String, CommandsInterface> entry : commands.entrySet()){
            CommandsInterface cmd = entry.getValue();
            Console.println(String.format(" %-30s - %s", cmd.getName(), cmd.getDescription()));
        }
    }

}

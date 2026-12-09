package common.commands;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Map;

/**
 * command of showing information about available commands
 */
public class HelpCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient Map<String, Command> commands;

    public HelpCommand() {
        super("help", "вывести справку по доступным командам");
    }

    /**
     * injects command registry map for dynamic help generation
     * @param commands map of all the registers command instances
     */
    public void setCommands(Map<String, Command> commands) {
        this.commands = commands;
    }

    /**
     * builds and returns formatted list of all available commands
     * @return alphabetically sorted help text with descriptions
     */
    @Override
    public Response execute() {
        if (commands == null || commands.isEmpty()) {
            return new Response("Ошибка: список команд не загружен", false);
        }

        StringBuilder helpText = new StringBuilder("Доступные команды:\n");
        commands.values().stream()
                .sorted(Comparator.comparing(Command::getName))
                .forEach(cmd ->
                        helpText.append(String.format(" %-25s - %s\n", cmd.getName(), cmd.getDescription()))
                );

        return new Response(helpText.toString(), true);
    }
}
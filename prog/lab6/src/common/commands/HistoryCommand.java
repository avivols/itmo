package common.commands;
import java.io.Serializable;

/**
 * command that displays 8 last executed commands
 * proceeds entirely on client side using HistoryManager
 */
public class HistoryCommand extends Command implements Serializable {

    public HistoryCommand() {
        super("history", "история команд");
    }

    /**
     * returns placeholder response
     * actual history printing handled be client
     * @return success message
     */
    @Override
    public Response execute() {
        return new Response("История хранится локально на клиенте", true);
    }
}
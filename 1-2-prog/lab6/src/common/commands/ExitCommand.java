package common.commands;
import java.io.Serializable;
/**
 * command that signals client application to terminate
 */
public class ExitCommand extends Command implements Serializable {
    public ExitCommand() {
        super("exit", "завершить клиент");
    }

    /**
     * returns exit signal response
     * client interprets it and braks main loop
     * @return confirmation message for shutdown
     */
    @Override
    public Response execute() { return new Response("Выход из клиента", true); }
}
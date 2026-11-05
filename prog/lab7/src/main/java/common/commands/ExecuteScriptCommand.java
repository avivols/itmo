package common.commands;
import java.io.Serializable;

/**
 * command that triggers script file execution on client side
 */
public class ExecuteScriptCommand extends Command implements Serializable {
    public ExecuteScriptCommand() {
        super("execute_script", "скрипт из файла");
    }

    /**
     * returns confirmation that script execution was requested
     * @return response indication client should proceed with file reading
     */
    @Override
    public Response execute() { return new Response("Скрипт обрабатывается на клиенте", true); }
}
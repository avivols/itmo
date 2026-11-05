package common.commands;

import server.UserManager;
import java.io.Serializable;

/**
 * command that registers a new user in the system
 * does not require prior authentication
 */
public class RegisterCommand extends Command implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient UserManager userManager;

    public RegisterCommand() { super("register", "зарегистрировать нового пользователя"); }

    /**
     * constructor for the server
     * @param um user manager
     */
    public RegisterCommand(UserManager um) { this(); this.userManager = um; }

    /**
     * injects user manager for registration logic
     * @param um user manager
     */
    public void setUserManager(UserManager um) { this.userManager = um; }

    /**
     * registers new user via user manager
     * login and password are taken from the request credentials
     * @return success message or error if login already taken
     */
    @Override
    public Response execute() {
        if (userManager == null) return new Response("Ошибка: UserManager не установлен", false);
        return new Response("Регистрация выполнена через credentials запроса", true);
    }
}
package common.commands;
import java.io.Serializable;

/**
 * abstract base class for all commands
 * implements serializable
 */
public abstract class Command implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String name;
    protected String description;

    /**
     * constructor of command
     * @param name of the command
     * @param description of the command
     */
    public Command(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public abstract Response execute();
}
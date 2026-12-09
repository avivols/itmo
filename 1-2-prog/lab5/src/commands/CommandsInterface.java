package commands;

public interface CommandsInterface {

    /**
     * return the name of the command
     * @return name of the command
     */
    String getName();

    /**
     * returns the description of the command
     * @return description
     */
    String getDescription();

    /**
     * executes the command
     * @param args arguments of the command
     */
    void execute(String[] args);
}

package commands;

import managers.CollectionManager;

/**
 * abstract class of the commands
 */
public abstract class AbstractCommand implements CommandsInterface{

    protected final String name;
    protected final String description;
    protected final CollectionManager manager;

    public AbstractCommand(String name, String description, CollectionManager manager){
        this.name = name;
        this.description = description;
        this.manager= manager;
    }

    @Override
    public String getName(){
        return name;
    }

    @Override
    public String getDescription(){
        return description;
    }

    public abstract void execute(String[] args);
}

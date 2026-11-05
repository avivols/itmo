package common.commands;
import java.io.Serializable;
import java.net.InetSocketAddress;

/**
 * wrapper for sending commands from client to server over udp
 * contains command, credentials and sender metadata
 */
public class Request implements Serializable {
    private static final long serialVersionUID = 1L;
    private Command command;
    private String username;
    private String password;
    private transient InetSocketAddress clientAddress;

    /**
     * creates request with command and user credentials
     * @param command executable command
     * @param username requesting user login
     * @param password requesting user password (raw)
     */
    public Request(Command command, String username, String password) {
        this.command = command;
        this.username = username;
        this.password = password;
    }

    /** @return executable command */
    public Command getCommand() { return command; }

    /** @return user login */
    public String getUsername() { return username; }

    /** @return user password */
    public String getPassword() { return password; }

    /**
     * returns command name for logging
     * @return command name or "null"
     */
    public String getCommandName() {
        return command != null ? command.getName() : "null";
    }

    /**
     * sets client address after deserialization on server side
     * required for sending response back to correct destination
     * @param address sender's socket address
     */
    public void setClientAddress(InetSocketAddress address) {
        this.clientAddress = address;
    }

    /** @return client socket address */
    public InetSocketAddress getClientAddress() { return clientAddress; }
}
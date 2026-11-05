package common.commands;
import java.io.Serializable;
import java.net.InetSocketAddress;

/**
 * wrapper for sending commands from client to server over udp
 * contains object and sender metadata
 */
public class Request implements Serializable {
    private static final long serialVersionUID = 1L;
    private Command command;
    private String username;
    private transient InetSocketAddress clientAddress;

    /**
     * creates request with command and username
     * @param command executable command
     * @param username requesting user
     */
    public Request(Command command, String username) {
        this.command = command;
        this.username = username;
    }

    public Command getCommand() {return command; }

    public String getUsername() { return username; }

    public String getCommandName() {
        return command != null ? command.getName() : "null";
    }

    /**
     * sets client address deserialization on server side
     * required for sending response back to correct destination
     * @param address sender's socket address
     */
    public void setClientAddress(InetSocketAddress address) {
        this.clientAddress = address;
    }

    public InetSocketAddress getClientAddress() { return clientAddress; }
}
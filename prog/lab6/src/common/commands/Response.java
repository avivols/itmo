package common.commands;
import java.io.Serializable;

/**
 * wrapper for sending execution results from server to client
 */
public class Response implements Serializable {
    private static final long serialVersionUID = 1L;
    private String message;
    private Object data;
    private boolean success;

    /**
     * creates response with message and success flag
     * @param message result description
     * @param success true if success
     */
    public Response(String message, boolean success) {
        this.message = message;
        this.success = success;
    }

    /**
     * creates response ith message, data, and success flag
     * @param message result description
     * @param data optional payload
     * @param success execution status
     */
    public Response(String message, Object data, boolean success) {
        this.message = message;
        this.data = data;
        this.success = success;
    }

    public String getMessage() { return message; }
    public Object getData() { return data; }
    public boolean isSuccess() { return success; }
}
package util;

/**
 * Util for working with console
 */
public class Console {
    public static final String PS1 = "$ ";
    public static final String PS2 = "> ";

    /**
     * prints message without returning to new line
     * @param message message
     */
    public static void print(Object message){
        System.out.print(message);
    }

    /**
     * prints message and returning to new line
     * @param message message
     */
    public static void println(Object message){
        System.out.println(message);
    }

    /**
     * prints error message
     * @param message message
     */
    public static void printError(Object message){
        System.out.println(("Ошибка: " + message));
    }
}

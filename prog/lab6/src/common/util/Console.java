package common.util;
public class Console {

    public static void print(Object message) { System.out.print(message); }
    public static void println(Object message) { System.out.println(message); }
    public static void printError(Object message) { System.out.println("Ошибка! " + message); }
}
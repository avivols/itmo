package exceptions;

/**
 * Thrown when the input in the script is incorrect
 */
public class IncorrectInputInScriptException extends Exception {
    public IncorrectInputInScriptException(){
        super("Некорректный ввод в скрипте");
    }

    public IncorrectInputInScriptException(String message){super(message);}
}
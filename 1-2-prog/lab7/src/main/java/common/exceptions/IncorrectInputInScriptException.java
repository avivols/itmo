package common.exceptions;
public class IncorrectInputInScriptException extends Exception {
    public IncorrectInputInScriptException() { super("Некорректный ввод в скрипте"); }
    public IncorrectInputInScriptException(String message) { super(message); }
}
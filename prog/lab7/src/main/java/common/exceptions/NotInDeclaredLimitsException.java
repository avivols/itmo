package common.exceptions;
public class NotInDeclaredLimitsException extends Exception {
    public NotInDeclaredLimitsException() { super("Значение не в допустимых пределах"); }
    public NotInDeclaredLimitsException(String msg) { super(msg); }
}
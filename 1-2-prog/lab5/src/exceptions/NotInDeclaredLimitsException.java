package exceptions;

/**
 * Thrown when sth is not in declared limits
 */
public class NotInDeclaredLimitsException extends Exception {
    public NotInDeclaredLimitsException(){
        super("Значение не в допустимых пределах");
    }

    public NotInDeclaredLimitsException(String msg){
        super(msg);
    }
}


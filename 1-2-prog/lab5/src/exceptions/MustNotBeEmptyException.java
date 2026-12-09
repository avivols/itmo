package exceptions;

/**
 * Thrown when the field is empty
 */
public class MustNotBeEmptyException extends Exception {
    public MustNotBeEmptyException(){
        super("Поле не должно быть пустым");
    }

    public MustNotBeEmptyException(String msg){
        super(msg);
    }
}

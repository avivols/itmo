package exceptions;

/**
 * Throw when the element is not found
 */
public class NotFoundException extends Exception {
    public NotFoundException(){
        super("Элемент не найден");
    }

    public NotFoundException(String msg){
        super(msg);
    }
}

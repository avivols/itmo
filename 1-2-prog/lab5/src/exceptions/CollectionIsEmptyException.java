package exceptions;

/**
 * Thrown when the collection is empty
 */
public class CollectionIsEmptyException extends Exception {
     public CollectionIsEmptyException(){super ("Коллекция пуста");}

    public CollectionIsEmptyException(String message){
         super(message);
    }
}

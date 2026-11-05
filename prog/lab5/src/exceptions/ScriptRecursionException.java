package exceptions;

/**
 * Thrown when script is infinitely recursive
 */
public class ScriptRecursionException extends Exception {
    public ScriptRecursionException(){
        super("Скрипты не могут быть бесконечно рекурсивными");
    }

    public ScriptRecursionException(String msg){
        super(msg);
    }
}

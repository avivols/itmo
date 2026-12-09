package common.exceptions;
public class FileRightsException extends Exception {
    public FileRightsException() { super("Недостаточно прав для доступа к файлу"); }
    public FileRightsException(String message) { super(message); }
}
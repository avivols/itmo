package common.util;
import java.io.*;
import java.util.Scanner;

/**
 * utility for basic file input/output operations with error handling
 */
public class FileManager {
    /**
     * reads entire file content as single string
     * @param fileName path to target file
     * @return file contents as string
     * @throws FileNotFoundException if file doesn't exist or cannot be read
     */
    public static String readFile(String fileName) throws FileNotFoundException {
        File file = new File(fileName);
        if (!file.exists()) throw new FileNotFoundException("Файл не найден: " + fileName);
        if (!file.canRead()) throw new FileNotFoundException("Нет прав на чтение: " + fileName);
        try (Scanner scanner = new Scanner(file)) {
            scanner.useDelimiter("\\Z");
            return scanner.hasNext() ? scanner.next() : "";
        }
    }

    /**
     * writes string ti file
     * @param fileName target file path
     * @param content data to write
     * @throws IOException if write fails or permission denied
     */
    public static void writeFile(String fileName, String content) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            fos.write(content.getBytes());
        }
    }

    /**
     * checks if specified file exists
     * @param fileName path to check
     * @return true if file exists, else false
     */
    public static boolean fileExists(String fileName) {
        return new File(fileName).exists();
    }
}
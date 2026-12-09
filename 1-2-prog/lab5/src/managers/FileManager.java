package managers;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

/**
 * Manager for working with files
 * Uses Scanner for reading and FileOutputStream for writing
 */
public class FileManager {

    /**
     * Reads the content of the file
     * @param fileName file name to read
     * @return contents of the file as a string
     * @throws FileNotFoundException if file not found
     */
    public static String readFile(String fileName) throws FileNotFoundException{
        Scanner scanner = new Scanner(new File(fileName));
        scanner.useDelimiter("\\Z");
        String content = scanner.hasNext() ? scanner.next() : "";
        scanner.close();
        return content;
    }

    /**
     * Writes the contents into the file
     * @param fileName file name to write
     * @param content contents to write
     * @throws IOException if error of writing
     */
    public static void writeFile(String fileName, String content) throws IOException{
        try (FileOutputStream fos = new FileOutputStream(fileName)){
            fos.write(content.getBytes());
        }
    }

    /**
     * Checks if file exists
     * @param fileName file name
     * @return true if exists, else false
     */
    public static boolean fileExists(String fileName){
        return new File(fileName).exists();
    }
}

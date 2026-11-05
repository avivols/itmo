package util;

import exceptions.MustNotBeEmptyException;
import exceptions.NotInDeclaredLimitsException;
import model.*;

import java.util.Scanner;

/**
 * Util for inputting data with validation
 */
public class InputReader {
    private Scanner scanner;

    public InputReader(Scanner scanner){
        this.scanner = scanner;
    }

    /**
     * gets scanner
     * @return scanner
     */
    public Scanner getScanner(){ return scanner;}

    /**
     * sets scanner
     * @param scanner scanner to set
     */
    public void setScanner(Scanner scanner){
        this.scanner = scanner;
    }

    public String readString(String prompt, boolean required) throws MustNotBeEmptyException{
        Console.print(prompt);
        String line = scanner.nextLine().trim();
        if (!required && line.isEmpty()) return null;
        if (required && line.isEmpty()){
            throw new MustNotBeEmptyException("Поле не должно быть пустым");
        }
        return line;
    }

    /**
     * @param prompt the prompt message
     * @param min minimum allowed value
     * @return the entered integer
     * @throws NotInDeclaredLimitsException if value <= min
     */
    public int readInt(String prompt, int min) throws NotInDeclaredLimitsException {
        while (true) {
            Console.print(prompt);
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                Console.printError("Введите число ");
                continue;
            }

            try {
                int val = Integer.parseInt(line);
                if (val <= min) {
                    Console.printError("Значение должно быть больше " + min);
                }
                return val;
            } catch (NumberFormatException e) {
                Console.printError("Недопустимый формат числа");
            }
        }
    }

    /**
     * @param prompt the prompt message
     * @param min minimum allowed value
     * @return the entered double
     * @throws NotInDeclaredLimitsException if value <= min
     */
    public Double readDouble(String prompt, double min) throws NotInDeclaredLimitsException {
        while (true) {
            Console.print(prompt);
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                Console.printError("Введите число ");
                continue;
            }
            try {
                double val = Double.parseDouble(line);
                if (val <= min) {
                    Console.println("Значение должно быть > " + min);
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                Console.printError("Недопустимый формат числа");
            }
        }
    }

    /**
     * @param <E> enum type
     * @param prompt the prompt message
     * @param enumClass the enum class
     * @return the entered enum value or null
     */
    public <E extends Enum<E>> E readEnum(String prompt, Class<E> enumClass) {
        Console.println("Доступные значения: " + MusicGenre.names());

        while (true) {
            Console.print(prompt);
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) return null;

            try {
                return Enum.valueOf(enumClass, line.toUpperCase());
            } catch (IllegalArgumentException e) {
                Console.printError("Некорректное значение");
            }
        }
    }

    /**
     * @return Coordinates object
     * @throws NotInDeclaredLimitsException if X <= -6
     * @throws MustNotBeEmptyException if X is null
     */
    public Coordinates readCoordinates() throws NotInDeclaredLimitsException, MustNotBeEmptyException {
        Console.println("Ввод координат ");
        Double x = readDouble("Введите X (больше -6): ", -6);

        while (true) {
            Console.print("Введите Y: ");
            try {
                double y = Double.parseDouble(scanner.nextLine().trim());
                return new Coordinates(x, y);
            } catch (NumberFormatException e) {
                Console.printError("Недопустимый формат числа");
            }
        }
    }

    /**
     * @return Album object
     * @throws MustNotBeEmptyException if name is empty
     * @throws NotInDeclaredLimitsException if tracks or length <= 0
     */
    public Album readAlbum() throws MustNotBeEmptyException, NotInDeclaredLimitsException {
        Console.println("Введите альбом");
        String name = readString("Название альбома: ", true);
        long tracks = readInt("Количество треков: ", 0);
        long length = readInt("Длина альбома (в минутах, целое число): ", 0);
        return new Album(name, tracks, length);
    }

    /**
     * @return MusicBand object
     * @throws MustNotBeEmptyException if name or coordinates is empty
     * @throws NotInDeclaredLimitsException if participants <= 0
     */
    public MusicBand readMusicBand() throws MustNotBeEmptyException, NotInDeclaredLimitsException {
        Console.println("Добавьте музыкальную группу");
        String name = readString("Название группы: ", true);
        Coordinates coords = readCoordinates();
        int participants = readInt("Количество участников: ", 0);
        MusicGenre genre = readEnum("Жанр (если их несколько, то введите преобладающий): ", MusicGenre.class);

        Album album;
        while (true) {
            Console.print("Добавить лучший альбом (да/нет/пропустите): ");
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("да") || answer.equals("д") || answer.equals("y") || answer.equals("yes")) {
                album = readAlbum();
                break;
            } else if (answer.equals("нет") || answer.equals("н") || answer.equals("n") || answer.equals("no")) {
                album = null;
                break;
            } else if (answer.trim().isEmpty()){
                album = null;
                break;
            } else {
                Console.printError("Некорректный ответ. Введите \"да\", \"нет\" или пропустите");
            }
        }
        return new MusicBand(name, coords, participants, genre, album);
    }
}

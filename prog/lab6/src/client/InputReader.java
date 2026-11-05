package client;

import common.exceptions.MustNotBeEmptyException;
import common.exceptions.NotInDeclaredLimitsException;
import common.model.Album;
import common.model.Coordinates;
import common.model.MusicBand;
import common.model.MusicGenre;
import common.util.Console;
import java.util.Scanner;

/**
 * util for input data from console with validation
 * blocks the input until the correct value is received
 */
public class InputReader {
    private final Scanner scanner;

    public InputReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public Scanner getScanner() {
        return scanner;
    }

    /**
     * reads a line with checking if it's null
     * @param prompt text
     * @param required if the field is necessary
     * @return input line
     * @throws MustNotBeEmptyException if required field is empty
     */
    public String readString(String prompt, boolean required) throws MustNotBeEmptyException {
        while (true) {
            Console.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                if (!required) return null;
                Console.printError("Поле не должно быть пустым.");
                continue;
            }
            return line;
        }
    }

    /**
     * reads int number with validation of minimum
     * @param prompt text
     * @param min minimal allowed number
     * @return input number
     * @throws NotInDeclaredLimitsException if val <=min
     */
    public int readInt(String prompt, int min) throws NotInDeclaredLimitsException {
        while (true) {
            Console.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                Console.printError("Введите число.");
                continue;
            }
            try {
                int val = Integer.parseInt(line);
                if (val <= min) {
                    Console.printError("Значение должно быть больше " + min);
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                Console.printError("Недопустимый формат числа.");
            }
        }
    }

    /**
     * reads double number with validation
     * @param prompt text
     * @param min minimal allowed value
     * @return input number
     * @throws NotInDeclaredLimitsException if val < min
     */
    public double readDouble(String prompt, double min) throws NotInDeclaredLimitsException {
        while (true) {
            Console.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                Console.printError("Введите число.");
                continue;
            }
            try {
                double val = Double.parseDouble(line);
                if (val <= min) {
                    Console.printError("Значение должно быть больше " + min);
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                Console.printError("Недопустимый формат числа.");
            }
        }
    }

    /**
     * reads an enum value by name, case-insensitive
     * display available options
     * @param prompt text
     * @param enumClass target enum class
     * @return matched enum constant or null if skipped
     */
    public <E extends Enum<E>> E readEnum(String prompt, Class<E> enumClass) {
        Console.println("(Доступно: " + MusicGenre.names() + ")");
        while (true) {
            Console.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) return null;
            try {
                return Enum.valueOf(enumClass, line.toUpperCase());
            } catch (IllegalArgumentException e) {
                Console.printError("Некорректное значение. Попробуйте снова.");
            }
        }
    }


    /**
     * reads coordinates
     * @return coordinates
     * @throws NotInDeclaredLimitsException if not in declared limits
     * @throws MustNotBeEmptyException if null
     */
    public Coordinates readCoordinates() throws NotInDeclaredLimitsException, MustNotBeEmptyException {
        Console.println("Ввод координат ");
        Double x = readDouble("X (должно быть > -6): ", -6);

        double y;
        while (true) {
            Console.print("Y: ");
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                Console.printError("Поле не может быть пустым.");
                continue;
            }
            try {
                y = Double.parseDouble(line);
                break;
            } catch (NumberFormatException e) {
                Console.printError("Недопустимый формат. Введите число.");
            }
        }
        return new Coordinates(x, y);
    }

    /**
     * reads album
     * @return album
     * @throws MustNotBeEmptyException if required field is null
     * @throws NotInDeclaredLimitsException if value is not in declared limits
     */
    public Album readAlbum() throws MustNotBeEmptyException, NotInDeclaredLimitsException {
        Console.println("Ввод лучшего альбома ");
        String name = readString("Название: ", true);
        long tracks = readInt("Количество треков (должно быть > 0): ", 0);
        long length = readInt("Длительность в минутах (должно быть > 0): ", 0);
        return new Album(name, tracks, length);
    }

    /**
     * reads band
     * @return MusicBand
     * @throws MustNotBeEmptyException if required field is null
     * @throws NotInDeclaredLimitsException if value is not in declared limits
     */
    public MusicBand readMusicBand() throws MustNotBeEmptyException, NotInDeclaredLimitsException {
        Console.println("Добавление музыкальной группы ");
        String name = readString("Название группы: ", true);
        Coordinates coords = readCoordinates();
        int participants = readInt("Количество участников (должно быть > 0): ", 0);
        MusicGenre genre = readEnum("Жанр (Enter для пропуска): ", MusicGenre.class);

        Album album = null;
        Console.print("Добавить лучший альбом? (да/нет/enter для пропуска): ");
        String answer = scanner.nextLine().trim().toLowerCase();
        if (answer.equals("да") || answer.equals("д") || answer.equals("yes") || answer.equals("y")) {
            album = readAlbum();
        }

        return new MusicBand(name, coords, participants, genre, album);
    }
}
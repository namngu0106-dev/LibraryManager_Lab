package librarymanagement;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputUtil {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static String readNonEmpty(String message) {
        while (true) {
            System.out.print(message);
            String value = SCANNER.nextLine();
            if (value != null && !value.trim().isEmpty()) {
                return value.trim();
            }
            System.out.println("Input must not be empty.");
        }
    }

    public static String readOptional(String message) {
        System.out.print(message);
        String value = SCANNER.nextLine();
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return value.trim();
    }

    public static int readInt(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            String value = SCANNER.nextLine();
            try {
                int number = Integer.parseInt(value.trim());
                if (number >= min && number <= max) {
                    return number;
                }
                System.out.println("Number must be from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    public static Integer readOptionalInt(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            String value = SCANNER.nextLine();
            if (value == null || value.trim().isEmpty()) {
                return null;
            }
            try {
                int number = Integer.parseInt(value.trim());
                if (number >= min && number <= max) {
                    return Integer.valueOf(number);
                }
                System.out.println("Number must be from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    public static LocalDate readDate(String message) {
        while (true) {
            System.out.print(message + " (DD/MM/YYYY): ");
            String value = SCANNER.nextLine();
            try {
                return LocalDate.parse(value.trim(), FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Example: 28/04/2026");
            }
        }
    }

    public static void pressEnterToContinue() {
        System.out.println("Press ENTER to continue...");
        SCANNER.nextLine();
    }
}

package az.bank.util;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class InputHelper {
    private static final Scanner scanner = new Scanner(System.in);

    private static String readLine() {
        try {
            return scanner.nextLine();
        } catch (NoSuchElementException e) {
            System.out.println("\nDaxiletmə sona çatdı. Proqram bağlanır.");
            System.exit(0);
            return null;
        }
    }

    public static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String line = readLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("❌ Zəhmət olmasa, düzgün rəqəm daxil edin.");
            }
        }
    }

    public static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            String line = readLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("❌ Zəhmət olmasa, düzgün rəqəm daxil edin.");
            }
        }
    }

    public static String readString(String message) {
        while (true) {
            System.out.print(message);
            String line = readLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("❌ Boş dəyər qəbul olunmur.");
        }
    }
}

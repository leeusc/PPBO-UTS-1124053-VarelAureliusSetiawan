package UTS.Util;

import java.util.Scanner;

public class CLIUtils {
    private static Scanner scanner;

    static {
        scanner = new Scanner(System.in);
    }

    public static int getInt() {
        return scanner.nextInt();
    }

    public static String getString() {
        return scanner.next();
    }

    public static int askForInt(String message) {
        System.out.print(message);
        return scanner.nextInt();
    }

    public static String askForString(String message) {
        System.out.print(message);
        return scanner.next();
    }

}
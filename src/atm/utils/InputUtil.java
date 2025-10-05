package atm.utils;

import java.util.Scanner;

public class InputUtil {
    private static Scanner sc = new Scanner(System.in);

    public static String readString(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }

    public static int readInt(String msg) {
        System.out.print(msg);
        return Integer.parseInt(sc.nextLine());
    }

    public static double readDouble(String msg) {
        System.out.print(msg);
        return Double.parseDouble(sc.nextLine());
    }
}

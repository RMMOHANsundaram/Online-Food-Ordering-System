package util;

import java.util.Scanner;

public class InputUtil {
    private static final Scanner sc = new Scanner(System.in);

    public static int readInt(String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine();
            try {
                return Integer.parseInt(s.trim());
            } catch (Exception e) {
                System.out.println("Invalid number. Try again!");
            }
        }
    }

    public static double readDouble(String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine();
            try {
                return Double.parseDouble(s.trim());
            } catch (Exception e) {
                System.out.println("Invalid decimal. Try again!");
            }
        }
    }

    public static String readLine(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }
}
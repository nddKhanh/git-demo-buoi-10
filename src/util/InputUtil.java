package util;

import java.util.Scanner;

public class InputUtil {
    private static final Scanner scanner = new Scanner(System.in);

    private InputUtil() {
    }

    // Đọc một dòng chữ.
    public static String readText(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    // Đọc một số nguyên, nhập sai thì yêu cầu nhập lại.
    public static int readInt(String message) {
        while (true) {
            try {
                return Integer.parseInt(readText(message));
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên.");
            }
        }
    }
}

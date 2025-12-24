package tax_cal_app;



import java.util.Scanner;

public class InputUtil {

    private static Scanner sc = new Scanner(System.in);

    public static int readInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Invalid number! Try again.");
            }
        }
    }

    public static double readDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Invalid input! Enter numeric value.");
            }
        }
    }

    public static String readString(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    public static boolean readYesNo(String msg) {
        while (true) {
            System.out.print(msg + " (Y/N): ");
            String s = sc.nextLine().trim();
            if (s.equalsIgnoreCase("Y")) return true;
            if (s.equalsIgnoreCase("N")) return false;
            System.out.println("Enter only Y or N!");
        }
    }
}
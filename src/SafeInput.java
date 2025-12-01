import java.util.Scanner;

public class SafeInput {
    private static Scanner scanner = new Scanner(System.in);

    public static String getRegExString(String prompt, String pattern) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.matches(pattern)) {
                return input;
            }
            System.out.println("Invalid input. Try again.");
        }
    }

    public static String getNonZeroLengthString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty.");
        }
    }

    public static int getRangedInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int input = Integer.parseInt(scanner.nextLine().trim());
                if (input >= min && input <= max) {
                    return input;
                }
            } catch (NumberFormatException e) {
                // ignore
            }
            System.out.println("Please enter a number between " + min + " and " + max);
        }
    }

    public static boolean getYNConfirm(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("Y")) return true;
            if (input.equals("N")) return false;
            System.out.println("Enter Y or N.");
        }
    }
}

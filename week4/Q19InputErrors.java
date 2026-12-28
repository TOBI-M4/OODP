package week4;

import java.util.Scanner;

public class Q19InputErrors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Enter a whole number: ");
            if (!sc.hasNextLine()) {
                System.out.println("\nNo input received.");
                return;
            }
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                System.out.println("You entered " + n);
                return;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, please try again.");
            }
        }
    }
}

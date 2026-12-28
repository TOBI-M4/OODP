package week4;

import java.io.FileReader;
import java.io.IOException;

public class Q05CheckedUnchecked {
    public static void main(String[] args) {
        // Checked: the compiler forces us to catch or declare it
        try (FileReader reader = new FileReader("missing.txt")) {
            System.out.println("File opened.");
        } catch (IOException e) {
            System.out.println("Checked exception: " + e.getMessage());
        }

        // Unchecked: the compiler does not force handling
        try {
            int[] a = new int[2];
            a[2] = 1;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Unchecked exception: " + e.getMessage());
        }
    }
}

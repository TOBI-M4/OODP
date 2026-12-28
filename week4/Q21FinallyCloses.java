package week4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Q21FinallyCloses {
    public static void main(String[] args) {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader("sample.txt"));
            System.out.println(reader.readLine());
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            // A database Connection is closed the same way
            if (reader != null) {
                try {
                    reader.close();
                    System.out.println("Reader closed.");
                } catch (IOException e) {
                    System.out.println("Could not close: " + e.getMessage());
                }
            }
        }
    }
}

package week4;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Q13TryWithResources {
    public static void main(String[] args) {
        Path path = Path.of("sample.txt");
        try {
            Files.writeString(path, "Hello\nJava Exception Handling\n");
            // reader is closed automatically, even if an exception occurs
            try (BufferedReader reader = Files.newBufferedReader(path)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}

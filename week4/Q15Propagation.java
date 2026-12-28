package week4;

import java.io.IOException;

public class Q15Propagation {
    static void method3() throws IOException {
        throw new IOException("Problem started in method3");
    }

    static void method2() throws IOException { method3(); }

    static void method1() throws IOException { method2(); }

    public static void main(String[] args) {
        try {
            method1();
        } catch (IOException e) {
            System.out.println("Caught in main: " + e.getMessage());
            e.printStackTrace(); // shows the path of propagation
        }
    }
}

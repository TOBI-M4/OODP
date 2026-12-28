package week4;

public class Q11FinallyBlock {
    static void divide(int a, int b) {
        try {
            System.out.println("Result: " + a / b);
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("finally always runs here.");
        }
    }

    public static void main(String[] args) {
        divide(10, 2);
        divide(10, 0);
    }
}

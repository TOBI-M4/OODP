package week4;

public class Q16Rethrow {
    static void process() {
        try {
            System.out.println(10 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Logged in process(), rethrowing...");
            throw e;
        }
    }

    public static void main(String[] args) {
        try {
            process();
        } catch (ArithmeticException e) {
            System.out.println("Handled again in main: " + e.getMessage());
        }
    }
}

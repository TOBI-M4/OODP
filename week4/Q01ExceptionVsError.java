package week4;

public class Q01ExceptionVsError {
    static void recurse() { recurse(); }

    public static void main(String[] args) {
        // Exception: a problem the program can reasonably handle
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }

        // Error: a serious JVM problem. Caught here ONLY for demonstration.
        try {
            recurse();
        } catch (StackOverflowError e) {
            System.out.println("Error occurred: StackOverflowError");
        }
    }
}

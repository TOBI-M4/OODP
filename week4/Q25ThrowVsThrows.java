package week4;

public class Q25ThrowVsThrows {
    // throw: actually raises an exception object, inside a method body
    static void useThrow(int n) {
        if (n < 0) throw new IllegalArgumentException("Negative value");
        System.out.println("Value: " + n);
    }

    // throws: declares in the signature what a method may pass to its caller
    static void useThrows() throws InterruptedException {
        Thread.sleep(100);
        System.out.println("Finished sleeping");
    }

    public static void main(String[] args) {
        try {
            useThrows();
            useThrow(-1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}

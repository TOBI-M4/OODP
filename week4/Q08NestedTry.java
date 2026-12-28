package week4;

public class Q08NestedTry {
    public static void main(String[] args) {
        try {
            int[] arr = {10, 20, 30};
            try {
                System.out.println(arr[0] / 0);
            } catch (ArithmeticException e) {
                System.out.println("Inner catch: " + e.getMessage());
            }
            System.out.println(arr[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch: " + e.getMessage());
        }
    }
}

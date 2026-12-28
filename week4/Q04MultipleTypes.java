package week4;

public class Q04MultipleTypes {
    public static void main(String[] args) {
        for (int choice = 1; choice <= 3; choice++) {
            try {
                if (choice == 1) {
                    System.out.println(5 / 0);
                } else if (choice == 2) {
                    int[] arr = new int[3];
                    System.out.println(arr[5]);
                } else {
                    String s = null;
                    System.out.println(s.length());
                }
            } catch (ArithmeticException e) {
                System.out.println("Arithmetic error: " + e.getMessage());
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid array index: " + e.getMessage());
            } catch (NullPointerException e) {
                System.out.println("Null reference used.");
            }
        }
    }
}

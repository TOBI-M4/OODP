package week4;

public class Q14MultiCatch {
    public static void main(String[] args) {
        String[] data = {"10", "xyz", "0"};
        for (String s : data) {
            try {
                System.out.println(50 / Integer.parseInt(s));
            } catch (NumberFormatException | ArithmeticException e) {
                System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
    }
}

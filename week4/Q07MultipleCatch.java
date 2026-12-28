package week4;

public class Q07MultipleCatch {
    public static void main(String[] args) {
        String[] inputs = {"5", "0", "abc"};
        for (String input : inputs) {
            try {
                System.out.println("100 / " + input + " = " + 100 / Integer.parseInt(input));
            } catch (NumberFormatException e) {
                System.out.println("Not a number: " + input);
            } catch (ArithmeticException e) {
                System.out.println("Division by zero.");
            } catch (Exception e) { // general catch must come last
                System.out.println("Other error: " + e);
            }
        }
    }
}

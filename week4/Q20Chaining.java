package week4;

public class Q20Chaining {
    static void loadData() throws Exception {
        try {
            Integer.parseInt("12a");
        } catch (NumberFormatException cause) {
            throw new Exception("Failed to load data", cause);
        }
    }

    public static void main(String[] args) {
        try {
            loadData();
        } catch (Exception e) {
            System.out.println("Message: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}

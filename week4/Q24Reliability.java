package week4;

public class Q24Reliability {
    public static void main(String[] args) {
        String[] orders = {"250", "100", "abc", "400"};
        int total = 0, failed = 0;

        // One bad record does not stop the remaining ones
        for (String order : orders) {
            try {
                total += Integer.parseInt(order);
                System.out.println("Processed: " + order);
            } catch (NumberFormatException e) {
                failed++;
                System.out.println("Skipped invalid order: " + order);
            }
        }
        System.out.println("Total = " + total + ", Failed = " + failed);
    }
}

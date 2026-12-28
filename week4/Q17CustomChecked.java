package week4;

public class Q17CustomChecked {
    // Extends Exception, so it is checked
    static class InsufficientFundsException extends Exception {
        InsufficientFundsException(String message) { super(message); }
    }

    static void withdraw(double balance, double amount) throws InsufficientFundsException {
        if (amount > balance) throw new InsufficientFundsException("Insufficient funds.");
        System.out.println("Withdrawal successful.");
    }

    public static void main(String[] args) {
        // Checked: removing this try-catch causes a compile error
        try {
            withdraw(500, 800);
        } catch (InsufficientFundsException e) {
            System.out.println("Checked: " + e.getMessage());
        }

        // Unchecked: compiles without try-catch; handled here so output continues
        try {
            String s = null;
            s.length();
        } catch (NullPointerException e) {
            System.out.println("Unchecked: NullPointerException");
        }
    }
}

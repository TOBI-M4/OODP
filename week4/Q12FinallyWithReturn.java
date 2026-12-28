package week4;

public class Q12FinallyWithReturn {
    static String fromTry() {
        try {
            return "Returned from try";
        } finally {
            System.out.println("finally runs before try's return completes");
        }
    }

    static String fromCatch() {
        try {
            throw new RuntimeException("problem");
        } catch (RuntimeException e) {
            return "Returned from catch";
        } finally {
            System.out.println("finally runs before catch's return completes");
        }
    }

    public static void main(String[] args) {
        System.out.println(fromTry());
        System.out.println(fromCatch());
    }
}

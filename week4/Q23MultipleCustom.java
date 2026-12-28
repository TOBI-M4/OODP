package week4;

public class Q23MultipleCustom {
    static class InvalidNameException extends Exception {
        InvalidNameException(String message) { super(message); }
    }

    static class InvalidSalaryException extends Exception {
        InvalidSalaryException(String message) { super(message); }
    }

    static void register(String name, double salary)
            throws InvalidNameException, InvalidSalaryException {
        if (name == null || name.isBlank()) throw new InvalidNameException("Name is empty.");
        if (salary <= 0) throw new InvalidSalaryException("Salary must be positive.");
        System.out.println("Registered: " + name);
    }

    static void attempt(String name, double salary) {
        try {
            register(name, salary);
        } catch (InvalidNameException e) {
            System.out.println("Name error: " + e.getMessage());
        } catch (InvalidSalaryException e) {
            System.out.println("Salary error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        attempt("Sita", 30000);
        attempt("", 20000);
        attempt("Ram", -5);
    }
}

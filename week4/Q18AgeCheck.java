package week4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Q18AgeCheck {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String message) { super(message); }
    }

    static void validate(int age) throws InvalidAgeException {
        if (age < 18) throw new InvalidAgeException("Age " + age + " is below 18.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        try {
            validate(sc.nextInt());
            System.out.println("Age accepted.");
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Age must be a whole number.");
        }
    }
}

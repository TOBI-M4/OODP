package week1;

import java.util.Scanner;

public class Q7 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the principal amount: ");
        double principal = sc.nextDouble();
        System.out.print("Enter the rate of interest (%): ");
        double rate = sc.nextDouble();
        System.out.print("Enter the time period (years): ");
        double time = sc.nextDouble();

        double interest = (principal * rate * time) / 100;
        System.out.println("Simple interest: " + interest);
        sc.close();
    }

}

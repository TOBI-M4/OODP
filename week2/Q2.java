package week2;

//Multilevel Inheritance
class Person {
 void displayInfo() {
     System.out.println("This is a person.");
 }
}

class Employee extends Person {
 void displayRole() {
     System.out.println("This person is an employee.");
 }
}

class Manager extends Employee {
 void displayDepartment() {
     System.out.println("This employee manages a department.");
 }
}

public class Q2 {
 public static void main(String[] args) {
     Manager manager = new Manager();
     manager.displayInfo();
     manager.displayRole();
     manager.displayDepartment();
 }
}
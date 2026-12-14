package week2;
//Access Parent Class Constructor using super()
class Animalss {
 Animalss() {
     System.out.println("Animal created");
 }
}

class Dogs extends Animalss {
 Dogs() {
     super(); // calls the Animal constructor
     System.out.println("Dog created");
 }
}

public class Q5 {
 public static void main(String[] args) {
     Dogs dogs = new Dogs();
 }
}
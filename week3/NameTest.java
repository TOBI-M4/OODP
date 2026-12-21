package week3workshop;

public class NameTest {
    public static void main(String[] args) {
        Name1 n = new Name1("Aayush", "Ghimire");
        System.out.println("Created: " + n);

        Name1 changed = new Name1("Sita", "Rai");

        System.out.println("Original: " + n);        
        System.out.println("New one:  " + changed); 
        System.out.println("Same object? " + (n == changed)); 
    }
}

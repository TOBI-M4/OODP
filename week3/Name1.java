package week3workshop;

public final class Name1 {
    private final String firstName;
    private final String lastName;

    public Name1(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }

    public String toString() {
        return firstName + " " + lastName;
    }
}
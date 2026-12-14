package week2;

class Vehiclee {

    void start() {
        System.out.println("Vehicle is starting...");
    }
}

class Carr extends Vehiclee {

    @Override
    void start() {
        super.start();
        System.out.println("Car is starting...");
    }
}

public class Q6 {

    public static void main(String[] args) {

        Carr obj = new Carr();

        obj.start();
    }
}
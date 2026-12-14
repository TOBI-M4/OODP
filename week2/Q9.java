package week2;

interface Runnable {

    void run();
}

class Caree implements Runnable {

    @Override
    public void run() {
        System.out.println("Car is running.");
    }
}

public class Q9 {

    public static void main(String[] args) {

        Caree obj = new Caree();

        obj.run();
    }
}
package week2;

interface Readable {

    void read();
}

interface Writable {

    void write();
}

class Book implements Readable, Writable {

    @Override
    public void read() {
        System.out.println("Reading a book.");
    }

    @Override
    public void write() {
        System.out.println("Writing in a book.");
    }
}

public class Q11 {

    public static void main(String[] args) {

        Book obj = new Book();

        obj.read();
        obj.write();
    }
}
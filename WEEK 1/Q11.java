package week1;

class Book {
    private String title;
    private String author;
    private int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Book [Title: " + title + ", Author: " + author + ", Year: " + year + "]";
    }
}

class Q11 {
    public static void main(String[] args) {
        Book book = new Book("The Alchemist", "Paulo Coelho", 1988);
        System.out.println(book);
    }
}
package homework4;

public class Main {
    public static void main(String[] args) {
        book b1 = new book("Clean Code", "Robert C. Martin", "1234567890");

        b1.printInfo();
        b1.borrowBook();
        b1.returnBook();
        book.libraryRules();
        b1.bookType();
    }
}

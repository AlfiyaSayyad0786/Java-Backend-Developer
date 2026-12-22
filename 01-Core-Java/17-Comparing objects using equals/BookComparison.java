class Book {
    int bookId;
    String bookName;

    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Book)) {
            return false;
        }

        Book b = (Book) obj;

        return this.bookId == b.bookId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(bookId);
    }
}

public class BookComparison {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java Programming");
        Book b2 = new Book(101, "Java Programming");

        System.out.println("Are books equal? " + b1.equals(b2));

        System.out.println("Book 1 HashCode: " + b1.hashCode());
        System.out.println("Book 2 HashCode: " + b2.hashCode());
    }
}
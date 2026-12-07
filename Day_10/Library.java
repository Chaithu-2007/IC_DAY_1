
import java.util.ArrayList;

class Book {
    int id;
    String name;
    boolean available = true;

    Book(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Member {
    String name;

    Member(String name) {
        this.name = name;
    }

    void borrow(Book b) {
        if (b.available) {
            b.available = false;
            System.out.println(name + " borrowed " + b.name);
        } else {
            System.out.println("Book not available");
        }
    }

    void returnBook(Book b) {
        b.available = true;
        System.out.println(name + " returned " + b.name);
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book b) {
        books.add(b);
    }

    void displayBooks() {
        for (Book b : books) {
            System.out.println(b.name + " " + b.available);
        }
    }

    public static void main(String[] args) {
        Library l = new Library();
        Book b1 = new Book(1, "Java");
        Book b2 = new Book(2, "Python");
        Member m = new Member("Anil");

        l.addBook(b1);
        l.addBook(b2);

        m.borrow(b1);
        m.borrow(b1);
        m.returnBook(b1);

        l.displayBooks();
    }
}

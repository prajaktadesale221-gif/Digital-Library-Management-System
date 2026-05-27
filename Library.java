import java.util.ArrayList;

public class Library {

    ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {

        books.add(book);

        System.out.println("Book Added Successfully");
    }

    public void displayBooks() {

        if (books.isEmpty()) {

            System.out.println("No Books Available");

        } else {

            for (Book b : books) {
                b.displayBook();
            }
        }
    }

    public void searchBook(String name) {

        boolean found = false;

        for (Book b : books) {

            if (b.getBookName().equalsIgnoreCase(name)) {

                b.displayBook();

                found = true;
            }
        }

        if (!found) {

            System.out.println("Book Not Found");
        }
    }
}
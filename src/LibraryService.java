import java.util.ArrayList;
import java.util.List;

public class LibraryService {

    private static LibraryService instance;
    private List<Book> books = new ArrayList<>();

    private LibraryService() {}

    public static LibraryService getInstance() {
        if (instance == null) {
            instance = new LibraryService();
        }
        return instance;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void borrowBook(String title, User user) {

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {

                if (!user.isMember()) {
                    System.out.println("User is not allowed to borrow");
                    return;
                }

                book.borrow(user);
                return;
            }
        }

        System.out.println("Book not found");
    }

    public void returnBook(String title) {

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                book.returnBook();
                return;
            }
        }

        System.out.println("Book not found");
    }
}
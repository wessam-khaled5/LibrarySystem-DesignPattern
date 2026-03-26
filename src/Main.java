public class Main {

    public static void main(String[] args) {

        
        LibraryService library = LibraryService.getInstance();

        
        Book book1 = LibraryBookFactory.createBook("digital", "Java Fundamentals");
        Book book2 = LibraryBookFactory.createBook("print", "Clean Architecture");
        Book book3 = LibraryBookFactory.createBook("archive", "Ancient Civilizations");

        
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

       
        User user1 = new User("Wessam", true);
        User user2 = new User("Guest", false);

       
        System.out.println("\n Borrowing with valid user ");
        library.borrowBook("Java Fundamentals", user1);
        library.borrowBook("Clean Architecture", user1);

        System.out.println("\n Borrowing with non-member ");
        library.borrowBook("Clean Architecture", user2);

        System.out.println("\n Trying restricted book ");
        library.borrowBook("Ancient Civilizations", user1);

       
        System.out.println("\n Returning book ");
        library.returnBook("Clean Architecture");

      
        System.out.println("\n Borrow after return ");
        library.borrowBook("Clean Architecture", user1);
    }
}
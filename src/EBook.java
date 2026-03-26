public class EBook extends Book {

    public EBook(String title) {
        super(title);
    }

    @Override
    public boolean borrow(User user) {
        System.out.println("Downloading EBook: " + title);
        return true;
    }
}
public class PhysicalBook extends Book {

    public PhysicalBook(String title) {
        super(title);
    }

    @Override
    public boolean borrow(User user) {
        if (isBorrowed) {
            System.out.println("Book already borrowed");
            return false;
        }

        isBorrowed = true;
        System.out.println("Shipping Physical Book: " + title);
        return true;
    }
}
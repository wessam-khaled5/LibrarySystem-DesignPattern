public class HistoricalBook extends Book {

    public HistoricalBook(String title) {
        super(title);
    }

    @Override
    public boolean borrow(User user) {
        System.out.println("Historical books cannot be borrowed");
        return false;
    }
}
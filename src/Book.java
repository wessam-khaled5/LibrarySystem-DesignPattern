public abstract class Book {

    protected String title;
    protected boolean isBorrowed;

    public Book(String title) {
        this.title = title;
        this.isBorrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public abstract boolean borrow(User user);

    public void returnBook() {
        isBorrowed = false;
        System.out.println(title + " returned successfully");
    }
}
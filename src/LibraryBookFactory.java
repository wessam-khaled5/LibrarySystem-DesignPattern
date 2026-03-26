public class LibraryBookFactory {

    public static Book createBook(String type, String title) {

        switch (type.toLowerCase()) {
            case "digital":
                return new EBook(title);

            case "print":
                return new PhysicalBook(title);

            case "archive":
                return new HistoricalBook(title);

            default:
                throw new IllegalArgumentException("Invalid book type");
        }
    }
}
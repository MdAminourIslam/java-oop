public class EBook extends Book {
    private String downloadUrl;
    private double sizeMB;

    public EBook(String isbn, String title, String author, double price, String downloadUrl, double sizeMB) {
        super(isbn, title, author, price); // calling parent constructor
        this.downloadUrl = downloadUrl;
        this.sizeMB = sizeMB;
    }

    @Override
    public String toString() {
        return super.toString() + ", Download URL: " + downloadUrl + ", Size: " + sizeMB + "MB";
    }
}

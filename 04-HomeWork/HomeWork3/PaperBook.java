public class PaperBook extends Book {
    private double shippingWeight;
    private int inStock;

    public PaperBook(String isbn, String title, String author, double price, double shippingWeight, int inStock) {
        super(isbn, title, author, price);
        this.shippingWeight = shippingWeight;
        this.inStock = inStock;
    }

    @Override
    public String toString() {
        return super.toString() + ", Shipping Weight: " + shippingWeight + "kg, In Stock: " + inStock;
    }
}

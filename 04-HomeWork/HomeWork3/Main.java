public class Main {
    public static void main(String[] args) {
        EBook ebook = new EBook("12345", "Java Programming", "Alice", 19.99, "www.ebooks.com/java", 5.4);
        PaperBook paperBook = new PaperBook("67890", "Data Structures", "Bob", 29.99, 1.2, 50);

        System.out.println("EBook: " + ebook);
        System.out.println("PaperBook: " + paperBook);
    }
}

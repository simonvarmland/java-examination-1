public class MangaBoxSet extends MangaProduct{

    private final int bookCount;

    MangaBoxSet(String name, int purchasePrice, int sellingPrice, int bookCount) {
        super(name, purchasePrice, sellingPrice);
        this.bookCount = bookCount;
    }

    public int getBookCount() {
        return bookCount;
    }

    @Override
    public void displayDetails() {
        System.out.println("[ MANGA BOXSET ]");
        System.out.println("Titel: " + getName());
        System.out.println("Böcker: " + getBookCount());
        displayPriceDetails();
    }
}

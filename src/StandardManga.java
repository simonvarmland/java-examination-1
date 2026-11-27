public class StandardManga extends MangaProduct {
    private final int volumeNumber;
    private final int pageCount;


    StandardManga(String name, int purchasePrice, int sellingPrice, int volumeNumber, int pageCount) {
        super(name, purchasePrice, sellingPrice);
        this.volumeNumber = volumeNumber;
        this.pageCount = pageCount;
    }

    public int getVolumeNumber() {
        return volumeNumber;
    }

    public int getPageCount() {
        return pageCount;
    }

    @Override
    public void displayDetails() {
        System.out.println("[ STANDARD MANGA ]");
        System.out.println("Titel: " + getName() + " - Volym: " + getVolumeNumber());
        System.out.println("Antal sidor: " + getPageCount());
        displayPriceDetails();
    }
}

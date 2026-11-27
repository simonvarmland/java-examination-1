public class DeluxeManga extends MangaProduct{
    private final int editionNumber;
    private final String includedVolumes;

    DeluxeManga(String name, int purchasePrice, int sellingPrice, int editionNumber, String includedVolumes) {
        super(name, purchasePrice, sellingPrice);
        this.editionNumber = editionNumber;
        this.includedVolumes = includedVolumes;
    }

    public int getEditionNumber() {
        return editionNumber;
    }

    public String getIncludedVolumes() {
        return includedVolumes;
    }

    @Override
    public void displayDetails() {
        System.out.println("-[ DELUXE MANGA ]-");
        System.out.println("Titel: " + getName() + " - Utgåva: " + getEditionNumber());
        System.out.println("Inkluderar volymerna: " + getIncludedVolumes());
        System.out.println("Inköpskostnad: " + getPurchasePrice() + " kr");
        System.out.println("Förväntat säljpris: " + getSellingPrice() + " kr");
        System.out.println("potentiell vinst: " +
                (getSellingPrice() - getPurchasePrice() + " kr") );

    }

}

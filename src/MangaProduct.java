public abstract class MangaProduct {
    private final String name;
    private final int purchasePrice;
    private int sellingPrice;

    MangaProduct(String name, int purchasePrice, int sellingPrice) {
        this.name = name;
        this.purchasePrice = purchasePrice;
        this.sellingPrice = sellingPrice;
    }

    public String getName() {
        return name;
    }

    public int getPurchasePrice() {
        return purchasePrice;
    }

    public int getSellingPrice() {
        return sellingPrice;
    }

    public abstract void displayDetails();


}

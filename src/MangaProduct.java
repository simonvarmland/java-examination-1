public abstract class MangaProduct {
    private final String name;
    private final int purchasePrice;
    private int sellingPrice;
    private static int productCount = 0;

    MangaProduct(String name, int purchasePrice, int sellingPrice) {
        this.name = name;
        this.purchasePrice = purchasePrice;
        this.sellingPrice = sellingPrice;
        productCount++;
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

    public static int getProductCount() {
        return productCount;
    }

    public void setSellingPrice(int newPrice) {
        if (sellingPrice == newPrice) {
            System.out.println("Säljpriset för " + name + " är redan " + sellingPrice + " kr");
        } else if (newPrice > 0) {
            sellingPrice = newPrice;
            System.out.println("Säljpriset för " + name + " uppdaterades till " + newPrice + " kr.");
        } else {
            System.out.println("Prisändring till " + newPrice + " kr nekades.");
            System.out.println("Säljpriset måste vara större än 0 kr.");
            System.out.println("Säljpriset är fortfarande " + sellingPrice + " kr");
        }
    }

    public int calculateProfit() {
        return sellingPrice - purchasePrice;
    }

    protected void displayPriceDetails() {
        System.out.println("Inköpskostnad: " + purchasePrice + " kr");
        System.out.println("Förväntat säljpris: " + sellingPrice + " kr");
        System.out.println("Potentiell vinst: " + calculateProfit() + " kr");
        System.out.println();
    }

    public abstract void displayDetails();


}

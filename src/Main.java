public class Main {
    static void main(String[] args) {

        StandardManga witchHatAtelier1 = new StandardManga
                ("Witch Hat Atelier Vol. 1", 60, 100, 1, 208);
        StandardManga witchHatAtelier2 = new StandardManga
                ("Witch Hat Atelier Vol. 2", 55, 100, 2, 192);
        DeluxeManga berserk1 = new DeluxeManga
                ("Berserk Deluxe Vol. 1", 250, 425, 1, "1-3");
        MangaBoxSet akira35thAnniversaryBoxSet = new MangaBoxSet
                ("AKIRA 35th Anniversary Box Set", 950, 1200, 6);


        System.out.println("════════════════════════════════════════");
        System.out.println("             M A N G A F L I P");
        System.out.println("          Manga Resale Portfolio");
        System.out.println("════════════════════════════════════════");
        System.out.println("\n01 / PRODUKTÖVERSIKT");
        System.out.println("────────────────────────────────────────────");
        System.out.println("Antal skapade produkter: " + MangaProduct.getProductCount() + "\n");

        showProduct(witchHatAtelier1);
        showProduct(witchHatAtelier2);
        showProduct(berserk1);
        showProduct(akira35thAnniversaryBoxSet);

        System.out.println("\n02 / PRISVALIDERING");
        System.out.println("────────────────────────────────────────────");

        berserk1.setSellingPrice(500);
        berserk1.setSellingPrice(500);
        berserk1.setSellingPrice(520);
        berserk1.setSellingPrice(-50);
        berserk1.setSellingPrice(0);

        System.out.println("\n03 / BUDSIMULERING");
        System.out.println("────────────────────────────────────────────");

        simulateOffers(berserk1);

        System.out.println("════════════════════════════════════════════");
        System.out.println("              SIMULERING AVSLUTAD");
        System.out.println("════════════════════════════════════════════");
    }

    public static void showProduct(MangaProduct mangaProduct) {
        mangaProduct.displayDetails();
    }

    public static void simulateOffers(MangaProduct mangaProduct) {
        System.out.println("Produkt: " + mangaProduct.getName());
        System.out.println("Annonspris: " + mangaProduct.getSellingPrice() + " kr");
        System.out.println("Inköpskostnad: " + mangaProduct.getPurchasePrice() + " kr\n");

        int sellingPrice = mangaProduct.getSellingPrice();
        int purchasePrice = mangaProduct.getPurchasePrice();

        for (int discount = 30; discount >= 0; discount = discount - 10) {
            int discountAmount = (sellingPrice * discount) / 100;
            int offerPrice = sellingPrice - discountAmount;
            int profit = offerPrice - purchasePrice;

            if (discount == 0) {
                System.out.println("────────────────────────────────────────────");
                System.out.println("[ ÖVERENSKOMMELSE ]\n");
                System.out.println("Köparen accepterar annonspriset: " + offerPrice + " kr");
                System.out.println("Vinst: " + profit + " kr\n");
            } else {
                System.out.println("  Köparen erbjuder: " + offerPrice + " kr");
                System.out.println("  Rabatt: " + discount + " %");
                System.out.println("  Potentiell vinst: " + profit + " kr\n");
            }
        }
    }
}

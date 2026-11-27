public class Main {
    static void main(String[] args) {

        StandardManga witchHatAtelier1 = new StandardManga
                ("Witch Hat Atelier", 60, 100, 1, 208);
        StandardManga witchHatAtelier2 = new StandardManga
                ("Witch Hat Atelier", 55, 100, 2, 192);
        DeluxeManga berserk1 = new DeluxeManga
                ("Berserk", 250, 425, 1, "1-3");



        System.out.println("════════════════════════════════════════");
        System.out.println("             M A N G A F L I P");
        System.out.println("          Manga Resale Portfolio");
        System.out.println("════════════════════════════════════════");
        System.out.println("\n[ PRODUKTÖVERSIKT ]\n");
        System.out.println("Antal skapade produkter: " + MangaProduct.getProductCount() + "\n");

        showProduct(witchHatAtelier1);
        showProduct(witchHatAtelier2);
        showProduct(berserk1);

        System.out.println("\n[ PRISVALIDERING ]");

        berserk1.setSellingPrice(500);
        berserk1.setSellingPrice(500);
        berserk1.setSellingPrice(520);
        berserk1.setSellingPrice(-50);
        berserk1.setSellingPrice(0);
    }

    public static void showProduct(MangaProduct mangaProduct) {
        mangaProduct.displayDetails();
    }
}

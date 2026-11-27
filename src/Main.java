public class Main {
    static void main(String[] args) {

        StandardManga Wha1 = new StandardManga
                ("Witch Hat Atelier", 60, 100, 1, 208);
        StandardManga Wha2 = new StandardManga
                ("Witch Hat Atelier", 55, 100, 2, 192);

        Wha1.displayDetails();
        System.out.println();
        Wha2.displayDetails();

    }
}

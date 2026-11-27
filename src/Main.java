public class Main {
    static void main(String[] args) {

        StandardManga witchHatAtelier1 = new StandardManga
                ("Witch Hat Atelier", 60, 100, 1, 208);
        StandardManga witchHatAtelier2 = new StandardManga
                ("Witch Hat Atelier", 55, 100, 2, 192);
        DeluxeManga berserk1 = new DeluxeManga
                ("Berserk", 250, 425, 1, "1-3");

        witchHatAtelier1.displayDetails();
        System.out.println();
        witchHatAtelier2.displayDetails();
        berserk1.displayDetails();
    }
}

# MangaFlip – Manga Resale Portfolio

## Om projektet

MangaFlip är ett konsolbaserat Java-program med inspiration från mitt eget intresse för att köpa och sälja manga.

Programmet hanterar tre olika produkttyper: standardmanga, deluxeutgåvor och box sets. Det visar produktinformation, beräknar potentiell vinst, validerar prisändringar och simulerar successivt högre köparbud för att visa hur vinsten påverkas vid olika försäljningspriser.

## 1. Hur programmet körs

Programmet är utvecklat i IntelliJ IDEA med Java 25.

1. Öppna projektet i IntelliJ IDEA.
2. Kontrollera att Java 25 är valt som Project SDK.
3. Öppna `Main.java` i `src`-mappen.
4. Kör programmet med den gröna körknappen.

Programmet kräver ingen användarinmatning eftersom produktinformationen redan är definierad i `Main`.

### Terminalutskrift

```text
════════════════════════════════════════
             M A N G A F L I P
          Manga Resale Portfolio
════════════════════════════════════════

01 / PRODUKTÖVERSIKT
────────────────────────────────────────────
Antal skapade produkter: 4

[ STANDARD MANGA ]
Titel: Witch Hat Atelier Vol. 1 - Volym: 1
Antal sidor: 208
Inköpskostnad: 60 kr
Förväntat säljpris: 100 kr
Potentiell vinst: 40 kr

[ STANDARD MANGA ]
Titel: Witch Hat Atelier Vol. 2 - Volym: 2
Antal sidor: 192
Inköpskostnad: 55 kr
Förväntat säljpris: 100 kr
Potentiell vinst: 45 kr

-[ DELUXE MANGA ]-
Titel: Berserk Deluxe Vol. 1 - Utgåva: 1
Inkluderar volymerna: 1-3
Inköpskostnad: 250 kr
Förväntat säljpris: 425 kr
Potentiell vinst: 175 kr

[ MANGA BOXSET ]
Titel: AKIRA 35th Anniversary Box Set
Böcker: 6
Inköpskostnad: 950 kr
Förväntat säljpris: 1200 kr
Potentiell vinst: 250 kr


02 / PRISVALIDERING
────────────────────────────────────────────
Säljpriset för Berserk Deluxe Vol. 1 uppdaterades till 500 kr.
Säljpriset för Berserk Deluxe Vol. 1 är redan 500 kr
Säljpriset för Berserk Deluxe Vol. 1 uppdaterades till 520 kr.
Prisändring till -50 kr nekades.
Säljpriset måste vara större än 0 kr.
Säljpriset är fortfarande 520 kr
Prisändring till 0 kr nekades.
Säljpriset måste vara större än 0 kr.
Säljpriset är fortfarande 520 kr

03 / BUDSIMULERING
────────────────────────────────────────────
Produkt: Berserk Deluxe Vol. 1
Annonspris: 520 kr
Inköpskostnad: 250 kr

  Köparen erbjuder: 364 kr
  Rabatt: 30 %
  Potentiell vinst: 114 kr

  Köparen erbjuder: 416 kr
  Rabatt: 20 %
  Potentiell vinst: 166 kr

  Köparen erbjuder: 468 kr
  Rabatt: 10 %
  Potentiell vinst: 218 kr

────────────────────────────────────────────
[ ÖVERENSKOMMELSE ]

Köparen accepterar annonspriset: 520 kr
Vinst: 270 kr

════════════════════════════════════════════
              SIMULERING AVSLUTAD
════════════════════════════════════════════
```

## 2. Problem och lösning

En sak jag hade svårt med under utvecklingen var att beräkna rabatten i budsimuleringen. Min första tanke var att multiplicera säljpriset med exempelvis 0.30 för att få fram 30 % rabatt.

Eftersom priserna är av typen `int` blev det ett problem då en sån beräkning ger en `double`.

Lösningen blev att istället multiplicera säljpriset med rabattprocenten och sedan dividera med 100. På så sätt kan jag fortsätta använda heltal och samtidigt låta rabattprocenten förändras för varje varv i loopen.

## 3. Hjälpmedel och egna anpassningar

Under utvecklingen har jag använt följande hjälpmedel och studiestöd:

- **ChatGPT** – Pedagogiskt stöd, kodförslag, kodgranskning, felsökning och diskussion kring olika lösningar.
- **IntelliJ IDEA** – Utvecklingsmiljö, felsökning och testning av programmet.
- **Jennifer (klasskamrat)** – Vi har pluggat mycket tillsammans över Discord, diskuterat olika lösningar och hjälpt varandra när vi har fastnat eller haft svårt att förstå något i koden.

Ett exempel på något jag själv ändrade i ett AI-förslag är budsimuleringen. Ursprungligen ökade rabatten för varje varv i for-loopen, vilket gjorde att köparens bud blev lägre.

Jag tyckte att det kändes mer naturligt att en köpare börjar med ett lågt bud och sedan höjer det. Därför valde jag att vända på loopen.

## 4. Utökning med en tredje subklass

Jag la till en tredje subklass, `MangaBoxSet`, som ärver från `MangaProduct`. Klassen har ett eget fält för antalet böcker, en konstruktor med `super(...)` och en egen version av `displayDetails()` med `@Override`.

I `Main` skapade jag ett nytt objekt:

```java
MangaBoxSet akira35thAnniversaryBoxSet = new MangaBoxSet
        ("AKIRA 35th Anniversary Box Set", 950, 1200, 6);
```

Sedan skickade jag objektet till den befintliga metoden:

```java
showProduct(akira35thAnniversaryBoxSet);
```

Jag behövde inte ändra `showProduct()` eftersom metoden tar emot objekt av typen `MangaProduct`, vilket även inkluderar dess subklasser.

Tack vare polymorfism körs den version av `displayDetails()` som tillhör objektets faktiska klass. Därför kunde jag lägga till den nya produkttypen utan att ändra någon av de befintliga metoderna.
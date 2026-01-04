
class Main {
    public static void main(String[] args) {
        // Ustawienia klientów
        int[] klienciPrzyStoliku = {0, 1, 2, 3, 4};
        int[] szanseklienciPrzyStoliku = {10, 20, 30, 30, 10};
        // Ustawienia profitow na kliencie
        int[] profitnaklienta = {15, 20, 25, 30, 40};
        int[] szanseprofitnaklienta = {45, 25, 15, 10, 5};
        // Ustawienia ile czasu klient siedzi przy stoliku
        int[] czasSpedzonyPrzyStole = {1, 2, 3, 4};
        int[] szanseczasSpedzonyPrzyStole = {30, 30, 25, 15};
        int kosztLokalu = 11000;
        int kosztPracownika = 6000;
        int iloscPracownikow = 3;

        Dochody.ObliczanieDochodow obliczanieDochodow = new Dochody.ObliczanieDochodow(
            klienciPrzyStoliku,
            szanseklienciPrzyStoliku,
            profitnaklienta,
            szanseprofitnaklienta,
            10,
            czasSpedzonyPrzyStole,
            szanseczasSpedzonyPrzyStole,
            8
        );

        int SredniProfit = obliczanieDochodow.sredniadochodow();
        System.out.println("Sredni dochod na restauracji: " + SredniProfit);
        System.out.println("=== Obliczanie dochodu na \"Czysto\" ===");
        System.out.println("Dochod restauracji, po odliczeniu lokalu i pracownikow: " + (SredniProfit - (iloscPracownikow * kosztPracownika) - kosztLokalu));

    }
}

package Pomocnicze;
import java.util.Arrays;
import java.util.Random;

public class LosujZSzansami {
    // Podane liczby i szanse, indeksy liczb muszą zgadzać się z indeksem szans
    private int[] liczby;
    private int[] szanse;
    private String nazwaZestawu;
    private Random rand = new Random();

    // Konstruktor zbierający dane
    public LosujZSzansami(int[] liczby, int[] szanse) {
        this.liczby = liczby;
        this.szanse = szanse;
    }

    // Losowanie liczby zgodnie z podanymi szansami
    public int losuj() {
        int r = rand.nextInt(100);
        int sumaSzans = 0;

        for(int i = 0; i<szanse.length; i++) {
            sumaSzans += szanse[i];
            if(r <= sumaSzans) return liczby[i];
        }
        // zabezpieczenie w przypadku błędu
        return -1;
    }

    public int[] getLiczby() {return liczby;}
    public int[] getSzanse() {return szanse;}

    @Override
    public String toString(){
        return nazwaZestawu + ": " + Arrays.toString(liczby) + " Szanse: " + Arrays.toString(szanse);
    }
}

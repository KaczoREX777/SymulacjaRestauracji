package Dochody;
import Pomocnicze.LosujZSzansami;

public class ObliczanieDochodow {
    int[] liczbaKlientowPrzyStoliku;
    int[] szanseliczbaKlientowPrzyStoliku;
    int[] profitNaKliencie;
    int[] szanseProfitNaKliencie;
    int iloscStolikow;
    int[] czasSpedzonyPrzyStole;
    int[] szanseczasSpedzonyPrzyStole;
    int godzinyPracy;

    public ObliczanieDochodow(int[] liczbaKlientowPrzyStoliku, int[] szanseliczbaKlientowPrzyStoliku, int[] profitNaKliencie, int[] szanseProfitNaKliencie, int iloscStolikow, int[] czasSpedzonyPrzyStole, int[] szanseczasSpedzonyPrzyStole, int godzinyPracy){
        this.liczbaKlientowPrzyStoliku = liczbaKlientowPrzyStoliku;
        this.szanseliczbaKlientowPrzyStoliku = szanseliczbaKlientowPrzyStoliku;
        this.profitNaKliencie = profitNaKliencie;
        this.szanseProfitNaKliencie = szanseProfitNaKliencie;
        this.iloscStolikow = iloscStolikow;
        this.czasSpedzonyPrzyStole = czasSpedzonyPrzyStole;
        this.szanseczasSpedzonyPrzyStole = szanseczasSpedzonyPrzyStole;
        this.godzinyPracy = godzinyPracy;
    }

    public int dochodRestauracji(){
        int dochodDziennyStolika = 0;
        for(int i=0; i<iloscStolikow;i++){
            dochodDziennyStolika += dochodDziennyStolika();
        }
        int dochodMiesieczny = dochodDziennyStolika * 30;
        return dochodMiesieczny;
    }

    private int dochodDziennyStolika(){
        int dochodDziennyStolika = 0;
        int aktualneGodzinyPracy = 0;
        LosujZSzansami klienciPrzyStoliku = new LosujZSzansami(liczbaKlientowPrzyStoliku, szanseliczbaKlientowPrzyStoliku);
        LosujZSzansami profitNaKliencieLosuj = new LosujZSzansami(profitNaKliencie, szanseProfitNaKliencie);
        LosujZSzansami czasSpedzonyPrzyStoleLosuj = new LosujZSzansami(czasSpedzonyPrzyStole, szanseczasSpedzonyPrzyStole);
        while(aktualneGodzinyPracy <= godzinyPracy){
            dochodDziennyStolika += klienciPrzyStoliku.losuj() * profitNaKliencieLosuj.losuj();
            aktualneGodzinyPracy += czasSpedzonyPrzyStoleLosuj.losuj();
        }
        //System.out.println("Dochod dzienny stolika: " + dochodDziennyStolika);
        return dochodDziennyStolika;
    }

    //Testujemy sredni dochod na 100 prob
    public int sredniadochodow(){
        int sredniaNa100Prob = 0;
        for(int i=0; i<100; i++){
            sredniaNa100Prob += dochodRestauracji();
        }
        sredniaNa100Prob = sredniaNa100Prob / 100;
        return sredniaNa100Prob;
    }
}

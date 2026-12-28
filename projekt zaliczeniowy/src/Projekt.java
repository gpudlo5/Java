import java.util.ArrayList;
import java.util.List;

/**
 * T09. Lista płac: ile kosztuje zespół i ile dostanie każdy pracownik?
 * Uruchomienie: java -cp out Projekt dane wyniki
 * Program MUSI przyjmować dwa argumenty: katalog z danymi i katalog na wyniki.
 * Prowadzący uruchomi go na innych danych w tym samym formacie (dane ukryte).
 */
public class Projekt {

    public static void main(String[] args) {
        String dane = args.length > 0 ? args[0] : "dane";
        String wyniki = args.length > 1 ? args[1] : "wyniki";

        List<String[]> pracownicy = Csv.wczytaj(dane + "/pracownicy.csv");
        System.out.println("Wczytano wierszy z pracownicy.csv: " + pracownicy.size());

        List<String> wynik = new ArrayList<>();        // wiersze pliku wynik.csv (bez nagłówka)
        List<String> odrzucone = new ArrayList<>();    // wiersze "id;powod"
        
        
        for (String[] p : pracownicy) {
            String id = p[0].trim();
            String umowa = ujednolicUmowe(p[3]);

            if (umowa == null) {
                odrzucone.add(id + ";umowa");
                continue;
            }
        }


        Csv.zapisz(wyniki + "/wynik.csv", "id;skladki;zdrowotna;zaliczka;netto;koszt_pracodawcy", wynik);
        Csv.zapisz(wyniki + "/odrzucone.csv", "id;powod", odrzucone);

        List<String> podsumowanie = new ArrayList<>();
        podsumowanie.add("liczba_pracownikow=" + 0);   // TODO: pracownicy w wyniku
        podsumowanie.add("odrzuceni=" + 0);   // TODO: wiersze odrzucone
        podsumowanie.add("suma_brutto=" + 0);   // TODO: suma brutto [zł]
        podsumowanie.add("suma_netto=" + 0);   // TODO: suma netto [zł]
        podsumowanie.add("suma_zaliczek=" + 0);   // TODO: suma zaliczek PIT [zł]
        podsumowanie.add("koszt_razem=" + 0);   // TODO: koszt pracodawcy razem [zł]
        podsumowanie.add("ulga_mlodych=" + 0);   // TODO: liczba osób z ulgą dla młodych
        podsumowanie.add("dzial_max_koszt=" + 0);   // TODO: dział z najwyższym kosztem pracodawcy
        Csv.zapisz(wyniki + "/podsumowanie.txt", "# podsumowanie", podsumowanie);
    }



    static String ujednolicUmowe(String tekst) {
        String t = tekst.trim().toLowerCase();
        if (t.equals("uop") || t.equals("umowa o pracę")) return "UoP";
        if (t.equals("uz") || t.equals("zlecenie")) return "UZ";
        return null;
    }


}

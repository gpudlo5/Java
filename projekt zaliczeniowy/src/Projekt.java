import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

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
        
        

        Set<String> widzianeId = new HashSet<>();

        double sumaBrutto = 0;
        double sumaNetto = 0;
        double sumaZaliczek = 0;
        double kosztRazem = 0;
        int ulgaMlodych = 0;
        Map<String, Double> kosztDzialow = new HashMap<>();

        for (String[] p : pracownicy) {
            String id = p[0].trim();
            String umowa = ujednolicUmowe(p[3]);
            String nazwisko = p[1].trim().toLowerCase();

            if (id.toLowerCase().contains("test") || nazwisko.contains("test")) {
                continue;}
            if (!widzianeId.add(id)) {
                continue;}

            if (umowa == null) {
                odrzucone.add(id + ";umowa");
                continue;
            }

            double brutto = przeczytajBrutto(p[4]);
            if (brutto <= 0) {
                odrzucone.add(id + ";brutto");
                continue;
            }

            LocalDate urodzony = przeczytajDate(p[5]);
            if (zaMlody(urodzony)) {
                odrzucone.add(id + ";data");
                continue;
            }

            // ulga: urodzeni po 31.01.2000 nie płacą zaliczki
            boolean ponizej26 = maUlge(urodzony);
            double skladki = Reguly.skladkiSpoleczne(brutto, umowa);
            double zdrowotna = Reguly.zdrowotna(brutto, skladki);
            double zaliczka = Reguly.zaliczkaPit(brutto, skladki, umowa, ponizej26);
            double netto = Csv.grosze(brutto - skladki - zdrowotna - zaliczka);
            double koszt = Reguly.kosztPracodawcy(brutto);

            wynik.add(id + ";" + Csv.kwota(skladki) + ";" + Csv.kwota(zdrowotna) + ";"
                + Csv.kwota(zaliczka) + ";" + Csv.kwota(netto) + ";" + Csv.kwota(koszt));

                
            sumaBrutto += brutto;
            sumaNetto += netto;
            sumaZaliczek += zaliczka;
            kosztRazem += koszt;
            if (ponizej26) {
                ulgaMlodych++;
            }
            String dzial = p[2].trim();
            kosztDzialow.put(dzial, kosztDzialow.getOrDefault(dzial, 0.0) + koszt);
        
        }

        String dzialMax = "";
        double kosztMax = 0;
        for (String d : kosztDzialow.keySet()) {
            if (kosztDzialow.get(d) > kosztMax) {
                kosztMax = kosztDzialow.get(d);
                dzialMax = d;
            }
        }




        Csv.zapisz(wyniki + "/wynik.csv", "id;skladki;zdrowotna;zaliczka;netto;koszt_pracodawcy", wynik);
        Csv.zapisz(wyniki + "/odrzucone.csv", "id;powod", odrzucone);

        List<String> podsumowanie = new ArrayList<>();
        podsumowanie.add("liczba_pracownikow=" + wynik.size());
        podsumowanie.add("odrzuceni=" + odrzucone.size());
        podsumowanie.add("suma_brutto=" + Csv.kwota(sumaBrutto));
        podsumowanie.add("suma_netto=" + Csv.kwota(sumaNetto));
        podsumowanie.add("suma_zaliczek=" + Csv.kwota(sumaZaliczek));
        podsumowanie.add("koszt_razem=" + Csv.kwota(kosztRazem));
        podsumowanie.add("ulga_mlodych=" + ulgaMlodych);
        podsumowanie.add("dzial_max_koszt=" + dzialMax);
        Csv.zapisz(wyniki + "/podsumowanie.txt", "# podsumowanie", podsumowanie);
    }



    static String ujednolicUmowe(String tekst) {
        String t = tekst.trim().toLowerCase();
        if (t.equals("uop") || t.equals("umowa o pracę")) return "UoP";
        if (t.equals("uz") || t.equals("zlecenie")) return "UZ";
        return null;
    }

    static double przeczytajBrutto(String tekst) {
        String t = tekst.trim();
        double kwota = Double.parseDouble(t);
        if (!t.contains(".")) {
            kwota = kwota / 100;}
        return kwota;
        }

    static LocalDate przeczytajDate(String tekst) {
        String t = tekst.trim();
        if (t.contains(".")) {
            return LocalDate.parse(t, DateTimeFormatter.ofPattern("dd.MM.yyyy"));
        }
        return LocalDate.parse(t);
    }

    static boolean maUlge(LocalDate urodzony) {
        return urodzony.isAfter(LocalDate.of(2000, 1, 31));
    }

    static boolean zaMlody(LocalDate urodzony) {
        return urodzony.isAfter(LocalDate.of(2011, 1, 31));
    }


}

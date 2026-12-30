/**
 * Testy reguł z pliku Reguly.java. Każdy test: opis, wynik policzony RĘCZNIE (rachunek w TESTY.md) i wywołanie metody.
 * Uruchomienie: java -cp out Testy. Program kończy się kodem 1, jeśli którykolwiek test nie przejdzie.
 * Wymaganie: co najmniej 12 testów; testy granic progów, przypadków brzegowych i reguł odrzucenia.
 */
public class Testy {

    static int liczba = 0;
    static int bledy = 0;

    public static void main(String[] args) {
        sprawdz("Składki UoP", 685.50, Reguly.skladkiSpoleczne(5000, "UoP"));

        sprawdz("Składki UZ", 563.00, Reguly.skladkiSpoleczne(5000, "UZ"));

        sprawdz("Zaokrąglanie składek", 0.14, Reguly.skladkiSpoleczne(1.01, "UoP"));

        sprawdz("Składka zdrowotna", 388.31, Reguly.zdrowotna(5000, 685.50));

        sprawdz("PIT UoP", 188, Reguly.zaliczkaPit(5000, 685.50, "UoP", false));

        sprawdz("PIT UZ", 426, Reguly.zaliczkaPit(5000, 563.00, "UZ", false));

        sprawdz("Ulga dla młodych UoP", 0, Reguly.zaliczkaPit(5000, 685.50, "UoP", true));

        sprawdz("Ulga dla młodych UZ", 0, Reguly.zaliczkaPit(5000, 563.00, "UZ", true));

        sprawdz("Minimalna zaliczka PIT", 0, Reguly.zaliczkaPit(1000, 137.10, "UoP", false));

        sprawdz("Koszt pracodawcy", 6024.00, Reguly.kosztPracodawcy(5000));

        sprawdz("Zaokrąglanie kosztu pracodawcy", 120.49, Reguly.kosztPracodawcy(100.01));

        sprawdz("Próbka P9707 - składki", 1118.15, Reguly.skladkiSpoleczne(8155.72, "UoP"));

        sprawdz("Próbka P9707 - zdrowotna", 633.38, Reguly.zdrowotna(8155.72, 1118.15));

        sprawdz("Próbka P9707 - PIT", 515, Reguly.zaliczkaPit(8155.72, 1118.15, "UoP", false));

        sprawdz("Podstawa w dol (UoP)", 84, Reguly.zaliczkaPit(4002.98, 548.81, "UoP", false));

        sprawdz("Podstawa w gore (UZ)", 342, Reguly.zaliczkaPit(4008.19, 451.32, "UZ", false));

        sprawdz("Podstawa rowno 50 groszy (UZ)", 88, Reguly.zaliczkaPit(1027.57, 115.70, "UZ", false));

        sprawdz("Umowa UoD odrzucona", true, Projekt.ujednolicUmowe("UoD") == null);
        sprawdz("Zlecenie to UZ", "UZ", Projekt.ujednolicUmowe("Zlecenie"));
        sprawdz("Grosze na zlote", 5063.03, Projekt.przeczytajBrutto("506303"));
        sprawdz("Brutto zero", 0.0, Projekt.przeczytajBrutto("0.00"));
        sprawdz("Ur. 31.01.2000 bez ulgi", false, Projekt.maUlge(Projekt.przeczytajDate("31.01.2000")));
        sprawdz("Ur. 01.02.2000 z ulga", true, Projekt.maUlge(Projekt.przeczytajDate("2000-02-01")));
        sprawdz("Ur. 31.01.2011 przyjety", false, Projekt.zaMlody(Projekt.przeczytajDate("2011-01-31")));
        sprawdz("Ur. 01.02.2011 odrzucony", true, Projekt.zaMlody(Projekt.przeczytajDate("2011-02-01")));

        podsumuj();
    }

    // ===== Narzędzia: nie trzeba zmieniać =====
    static void sprawdz(String opis, double oczekiwane, double wynik) {
        wypisz(opis, Math.abs(oczekiwane - wynik) < 0.000001, oczekiwane, wynik);
    }

    static void sprawdz(String opis, int oczekiwane, int wynik) {
        wypisz(opis, oczekiwane == wynik, oczekiwane, wynik);
    }

    static void sprawdz(String opis, boolean oczekiwane, boolean wynik) {
        wypisz(opis, oczekiwane == wynik, oczekiwane, wynik);
    }

    static void sprawdz(String opis, String oczekiwane, String wynik) {
        wypisz(opis, oczekiwane.equals(wynik), oczekiwane, wynik);
    }

    static void wypisz(String opis, boolean ok, Object oczekiwane, Object wynik) {
        liczba++;
        if (ok) {
            System.out.println("OK    " + opis);
        } else {
            bledy++;
            System.out.println("BLAD  " + opis + ": oczekiwane " + oczekiwane + ", jest " + wynik);
        }
    }

    static void podsumuj() {
        System.out.println("Testow: " + liczba + ", bledow: " + bledy);
        if (bledy > 0) {
            System.exit(1);
        }
    }
}
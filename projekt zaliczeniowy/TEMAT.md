# T09. Lista płac: ile kosztuje zespół i ile dostanie każdy pracownik?

Zestaw dla indeksu **09**. Ten sam temat mogą mieć inne osoby: ich dane i problemy w danych są inne.

Firma logistyczna przenosi listę płac z arkusza do własnego programu. Kadry chcą przed wdrożeniem porównać wyniki programu z arkuszem i znać koszt wynagrodzeń w każdym dziale. Uwaga: parametry są uproszczonym modelem dydaktycznym (podanym w tej karcie), a nie pełnymi przepisami podatkowymi.

**Pytanie biznesowe:** Ile wynosi koszt wynagrodzeń w każdym dziale i ile wypłacimy netto?

**Na zajęciach:** zaokrąglenia i kolejność działań (zaj. 1), warunki (zaj. 2), metody i testy (zaj. 4).

## Dane (katalog `dane/`)

### pracownicy.csv

| kolumna | znaczenie |
|---|---|
| `id` | identyfikator pracownika |
| `nazwisko` | nazwisko i imię |
| `dzial` | dział |
| `umowa` | UoP = umowa o pracę, UZ = umowa zlecenie |
| `brutto` | wynagrodzenie brutto za styczeń 2026 [zł] |
| `data_urodzenia` | data urodzenia |

Opis kolumn podaje znaczenie zamierzone. Prawdziwe dane bywają od niego różne (formaty, jednostki, powtórzenia, wiersze, które nie powinny trafić do rozliczenia). Znalezienie i obsłużenie tego w kodzie jest częścią zadania. Uwaga: program będzie uruchomiony na danych ukrytych z problemami tego samego rodzaju, ale w innych wierszach.

## Reguły biznesowe

1. Składki społeczne pracownika: UoP 13,71% brutto, UZ 11,26% brutto; do grosza.
2. Składka zdrowotna = 9% × (brutto − składki społeczne); do grosza.
3. Koszty uzyskania przychodu: UoP 250,00 zł; UZ 20% × (brutto − składki społeczne), do grosza.
4. Podstawa = brutto − składki − koszty, zaokrąglona do pełnych złotych (najmniej 0). Zaliczka = podstawa × 12% − kwota zmniejszająca (UoP 300 zł, UZ 0 zł), zaokrąglona do pełnych złotych, najmniej 0.
5. Osoba, która 31.01.2026 r. nie ukończyła 26 lat (urodzona po 31.01.2000), ma zaliczkę 0. Netto = brutto − składki − zdrowotna − zaliczka.
6. Koszt pracodawcy = brutto + składki pracodawcy 20,48% brutto (do grosza).

## Reguły odrzucenia

Identyfikator w `odrzucone.csv`: id pracownika; reguły w kolejności: umowa, brutto, data.

| powód (dokładnie ten tekst) | kiedy |
|---|---|
| `umowa` | rodzaj umowy inny niż UoP albo UZ |
| `brutto` | brutto ≤ 0 |
| `data` | data urodzenia późniejsza niż 31.01.2011 (mniej niż 15 lat) |

Wiersz odrzucony nie wchodzi do obliczeń. Wiersze, które nie są prawdziwymi danymi (np. testowe, powtórzone), pomijamy bez wpisu do `odrzucone.csv`.

## Wymagane metody w `src/Reguly.java`

Sygnatur nie wolno zmieniać. Pieniądze zaokrąglamy do grosza: `Math.round(x * 100) / 100.0`.

| metoda | co zwraca |
|---|---|
| `static double skladkiSpoleczne(double brutto, String umowa)` | umowa "UoP" albo "UZ"; do grosza |
| `static double zdrowotna(double brutto, double skladki)` | 9% × (brutto − składki), do grosza |
| `static double zaliczkaPit(double brutto, double skladki, String umowa, boolean ponizej26)` | zaliczka w pełnych złotych |
| `static double kosztPracodawcy(double brutto)` | brutto + 20,48% brutto |

## Wyniki (katalog `wyniki/`)

- `wynik.csv`: nagłówek `id;skladki;zdrowotna;zaliczka;netto;koszt_pracodawcy`; jedna linia na pracownika. Separator średnik, kwoty z kropką i dwoma miejscami po przecinku.
- `odrzucone.csv`: nagłówek `id;powod`.
- `podsumowanie.txt`: linie `klucz=wartość`:

  - `liczba_pracownikow`: pracownicy w wyniku
  - `odrzuceni`: wiersze odrzucone
  - `suma_brutto`: suma brutto [zł]
  - `suma_netto`: suma netto [zł]
  - `suma_zaliczek`: suma zaliczek PIT [zł]
  - `koszt_razem`: koszt pracodawcy razem [zł]
  - `ulga_mlodych`: liczba osób z ulgą dla młodych
  - `dzial_max_koszt`: dział z najwyższym kosztem pracodawcy

Uruchomienie: `javac -d out src/*.java` i `java -cp out Projekt dane wyniki`.

## Próbka do rachunku ręcznego

`dane/probka_reczna.csv` zawiera 6 identyfikatorów. Dla każdego w `RACHUNEK.md`: co jest w pliku, co z tym zrobiłeś, wynik policzony ręcznie (kalkulator, bez programu) i porównanie z wynikiem programu.

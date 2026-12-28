# PLAN – Projekt T09: Lista płac

## Zadanie własnymi słowami
Program będzie używany przez dział kadr firmy logistycznej do porównania wyników z arkuszem.
Dla każdego pracownika liczy składki, zaliczkę, wypłatę netto i koszt pracodawcy za styczeń 2026.
Odpowiedzią na pytanie biznesowe jest koszt wynagrodzeń w każdym dziale i łączna kwota netto do wypłaty.

## Reguły, które łatwo pomylić
- Ulga: tylko urodzeni po 31.01.2000, urodzony dokładnie tego dnia płaci zaliczkę
- Zaokrąglenia: składki i zdrowotna do grosza, podstawa i zaliczka do pełnych złotych
- Koszty uzyskania: UoP stałe 250 zł, UZ 20% od (brutto minus składki)
- Kwota zmniejszająca 300 zł przysługuje tylko przy UoP, a zaliczka nie może być ujemna
- Odrzucenia w kolejności umowa, brutto, data: wiersz dostaje tylko pierwszy powód

## Co może być nie tak z danymi
- Rodzaj umowy zapisany różnie (uop, UOP, umowa o pracę, uz, Zlecenie) i typy spoza listy
- Daty urodzenia w dwóch formatach: RRRR-MM-DD oraz DD.MM.RRRR
- Kwoty brutto bez części dziesiętnej, które wyglądają na grosze
- Brutto równe zero lub ujemne oraz daty urodzenia z przyszłości
- Powtórzone i testowe wiersze, które należy pominąć bez wpisu do odrzuconych

## Plan testów
- skladkiSpoleczne: UoP, UZ oraz wynik wymagający zaokrąglenia do grosza
- zdrowotna: zwykła kwota i przypadek z zaokrągleniem do grosza
- zaliczkaPit: UoP, UZ, ulga, zaliczka równa 0, podstawa zaokrąglana w górę, w dół i od 50 groszy
- kosztPracodawcy: kwota okrągła i kwota wymagająca zaokrąglenia


## Plan programu
1. Wczytanie pracownicy.csv
2. Czyszczenie: ujednolicenie umowy, daty i kwoty (grosze na złote)
3. Odrzucenia: umowa, brutto, data
4. Obliczenia metodami z Reguly, ulga na podstawie daty urodzenia, netto
5. Sumy ogólne i koszt w działach
6. Zapis wynik.csv, odrzucone.csv i podsumowanie.txt
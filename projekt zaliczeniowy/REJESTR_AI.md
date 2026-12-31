# Rejestr użycia AI

## Wpis 1 — 2026-12-27
**Cel:** Poznanie sposobu zabezpieczenia metod przed otrzymaniem nieobsługiwanych danych wejściowych
**Prompt:** "Mam metodę, która oblicza składki pracownika na podstawie rodzaju umowy. Dopuszczam tylko dwa rodzaje umów, ale nie wiem, co najlepiej zrobić, jeśli ktoś przekaże do niej inną wartość. Nie chciałabym, żeby program po prostu zwracał zero, bo wtedy mogłabym nie zauważyć błędnych danych. Jak najlepiej zabezpieczyć taką metodę?"
**Odpowiedź AI (skrót):** Najlepszym rozwiązaniem będzie zastosowanie zasady fail fast
Teraz przekazanie nieobsługiwanej wartości spowoduje zgłoszenie wyjątku IllegalArgumentException.
**Jak sprawdziłam:** Sprawdziłam, jak zachowuje się metoda skladkiSpoleczne() dla nieprawidłowcyh wartości po dodaniu IllegalArgumentException
**Decyzja:** przyjęte

## Wpis 2 — 2026-12-27
**Cel:** Zrozumienie różnicy między porównywaniem referencji a porównywaniem zawartości napisów w Javie
**Prompt:** "W moim programie porównuję tekstowe wartości, na przykład rodzaj umowy pracownika z określonym napisem. Który sposób jest właściwy, jeśli chcę mieć pewność, że porównuję faktyczną zawartość tekstu, a nie coś innego?"
**Odpowiedź AI (skrót):** W Javie do porównywania zawartości napisów używaj metody equals(), a nie operatora ==.
**Jak sprawdziłam:** Przeanalizowałam porównania rodzaju umowy w pliku Reguly.java i sprawdziłam, czy zastosowany zapis pozwala porównywać zawartość tekstu oraz uniknąć błędu w przypadku wartości null
**Decyzja:** przyjęte


## Wpis 3 — 2026-12-28
**Cel:** Poznanie sposobu dokładnego porównywania dat i sprawdzania, czy pracownik kwalifikuje się do ulgi ze względu na wiek
**Prompt:** "W moim programie muszę sprawdzić, czy pracownik kwalifikuje się do ulgi podatkowej ze względu na wiek. Data graniczna jest dokładnie określona, a osoby urodzone w tym dniu nie mogą otrzymać ulgi. Jak najlepiej porównywać takie daty w Javie, żeby uniknąć błędów wynikających z porównywania tekstu?"
**Odpowiedź AI (skrót):** W Javie najlepiej użyć klasy LocalDate z pakietu java.time i metody isBefore(), ponieważ data graniczna nie jest wliczana.
**Jak sprawdziłam:** Przeanalizowałam sposób przetwarzania dat urodzenia w programie i porównałam warunek kwalifikacji do ulgi z datą granicznę 31.01.2000
**Decyzja:** zmienione - użycie isAfter() zamiast isBefore()


## Wpis 4 — 2026-12-28
**Cel:** Poznanie sposobu przechowywania i aktualizowania sum kosztów pracodawcy dla poszczególnych działów
**Prompt:** "Mam listę pracowników, a każdy z nich należy do jednego działu i ma wyliczony indywidualny koszt zatrudnienia. Na końcu programu muszę znaleźć dział, którego łączny koszt jest największy. Nie chciałabym tworzyć osobnych zmiennych dla każdego działu, bo ich liczba może się zmieniać. Jak można to rozwiązać?"
**Odpowiedź AI (skrót):** Wystarczy przejść po liście pracowników:
Map<String, Double> kosztyDzialow = new HashMap<>();
**Jak sprawdziłam:** Przeanalizowałam fragment programu odpowiedzialny za sumowanie kosztów według działów i sprawdziłam, czy kolejne wartości są dodawane do odpowiedniego działu
**Decyzja:** przyjęte


## Wpis 5 — 2026-12-28
**Cel:** Poznanie sposobów normalizowania tekstowych danych wejściowych, aby różne zapisy tego samego rodzaju umowy były rozpoznawane jednakowo
**Prompt:** "W danych wejściowych ta sama umowa może być zapisana wielkimi lub małymi literami albo pełną nazwą. Nie chcę tworzyć osobnego warunku dla każdego możliwego zapisu w całym programie. Jak najlepiej przygotować dane, żeby później wszystkie obliczenia korzystały już z jednego standardowego oznaczenia?"
**Odpowiedź AI (skrót):** - trim() – usuwa zbędne spacje z początku i końca napisu.
- toUpperCase(Locale.ROOT) – zamienia litery na wielkie, niezależnie od ustawień językowych systemu.
**Jak sprawdziłam:** Sprawdziłam, czy metoda usuwa zbędne spacje oraz ujednolica wielkość liter przed dalszym przetwarzaniem
**Decyzja:** przyjęte


## Wpis 6 — 2026-12-28
**Cel:** Poznanie sposobu rozpoznawania różnych formatów kwot i unikania nieprawidłowego przeliczania wartości zapisanych w groszach
**Prompt:** "Zauważyłam, że w pliku z wynagrodzeniami niektóre wartości są zapisane z częścią dziesiętną, a inne jako duże liczby całkowite. Zgodnie z danymi te drugie mogą oznaczać grosze. Jak można rozpoznać taki przypadek i przeliczyć kwotę bez przypadkowego zmieniania poprawnych wartości?"
**Odpowiedź AI (skrót):** W tym przypadku najlepiej zastosować normalizację wynagrodzeń podczas wczytywania pliku oraz używać klasy BigDecimal zamiast double
**Jak sprawdziłam:** Porównałam sposób normalizacji kwot z wartościami występującymi w pliku pracownicy.csv i sprawdziłam, czy prawidłowe kwoty dziesiętne nie są niepotrzebnie przeliczane
**Decyzja:** odrzucone, wykorzystałam pomysł normalizacji kwot, ale nie zastosowałam BigDecimal


## Wpis 7 — 2026-12-29
**Cel:** Poznanie sposobu obsługi kilku formatów dat bez konieczności powtarzania kodu odpowiedzialnego za ich odczytywanie
**Prompt:** "Otrzymuję daty z pliku w dwóch różnych zapisach. Chciałabym, żeby program niezależnie od formatu zamieniał je na jeden typ danych, na którym później będę mogła wykonywać porównania. Jak najlepiej to zorganizować, żeby nie powtarzać kodu?"
**Odpowiedź AI (skrót):** Najlepiej utworzyć jedną metodę pomocniczą, która będzie obsługiwała oba formaty daty i zawsze zwracała obiekt LocalDate.
**Jak sprawdziłam:** Przeanalizowałam metodę pomocniczą odpowiedzialną za odczytywanie dat i sprawdziłam, czy oba formaty występujące w pliku wejściowym są zamieniane na LocalDate
**Decyzja:** przyjęte


## Wpis 8 — 2026-12-29
**Cel:** Zrozumienie, jak zachować wymaganą kolejność walidacji danych i zapisać tylko pierwszy powód odrzucenia pracownika.
**Prompt:** "W moim programie sprawdzam poprawność danych pracownika. Może się zdarzyć, że jeden rekord ma jednocześnie nieprawidłowy rodzaj umowy, błędną kwotę brutto i niepoprawną datę urodzenia. W wymaganiach mam określoną kolejność sprawdzania tych pól i chcę zapisać tylko pierwszy wykryty powód odrzucenia. Jak zorganizować przetwarzanie takiego rekordu, żeby po jego odrzuceniu program nie wykonywał już kolejnych obliczeń?"
**Odpowiedź AI (skrót):** W Twoim przypadku najlepiej zastosować walidację sekwencyjną z wczesnym zakończeniem przetwarzania rekordu (early return).
**Jak sprawdziłam:** Porównałam zaproponowaną kolejność walidacji z wymaganiami projektu i sprawdziłam, czy program zapisuje tylko pierwszy powód odrzucenia, nie wykonując dalszych obliczeń dla niepoprawnego rekordu.
**Decyzja:** przyjęte





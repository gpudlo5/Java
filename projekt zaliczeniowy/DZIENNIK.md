# Dziennik pracy

## 2026-12-26
- Zrobiłam: zapoznałam się z tematem i rozpisałam plan
- Odkryłam: program musi uwzględniać nie tylko wynagrodzenia netto pracowników, ale też całkowity koszt ich zatrudnienia dla pracodawcy
- Problem / pytanie: dane są w różnych formatach i trzeba je ujednolicić, żeby program poprawnie je czytał
- Następny krok: założenie repozytorium i rozpoczęcie pisania kodu


## 2026-12-27
- Zrobiłam: utworzyłam repozytorium, dodałam początkowe pliki, przygotowałam Reguly.java z metodami obliczającymi składki społeczne, składkę zdrowotną, zaliczkę PIT i koszt pracodawcy
- Odkryłam: wykorzystanie throw new IllegalArgument Exception, żeby zgłosić błąd w przypadku przekazania do metody niepoprawnego rodzaju umowy
- Problem / pytanie: przełożenie reguł z dokumentacji na konkretne działania matematyczne w odpowiedniej kolejności
- Następny krok: przygotowanie w głównym programie metody do ujednolicania i sprawdzania danych wejściowych


## 2026-12-28
- Zrobiłam: rozbudowałam Projekt.java o metody pomocnicze do normalizacji nazw umów, odczytywania kwot brutto i rozpoznawania dat urodzenia. Dodałam również warunki sprawdzające wiek pracowników i możliwość skorzystania z ulgi dla młodych
- Odkryłam: do sprawdzania progów wieku można wykorzystać porównanie LocalDate metodą isAfter()
- Problem / pytanie: ustalenie sposobu rozpoznawania kwot zapisanych w groszach, żeby nie dzielić przez 100 prawidłowych kwot
- Następny krok: dokończenie głównej części programu 


## 2026-12-29
- Zrobiłam: rozbudowałam Projekt.java o przetwarzanie kolejnych pracowników, odrzucanie niepoprawnych rekordów i wykonywanie obliczeń z wykorzystaniem metod z Reguły.java
- Odkryłam: do obliczania kosztów w poszczególnych działach można wykorzystać HashMap, w której nazwa działu jest kluczem, a suma kosztów pracodawcy wartością. Pozwala to później znaleźć dział generujący największy koszt 
- Problem / pytanie: trzeba było zachować wymaganą kolejność sprawdzania błędów, ponieważ jeden rekord może zawierać więcej niż jeden problem
- Następny krok: przygotowanie testów metod i sprawdzenie poprawności obliczeń


## 2026-12-30
- Zrobiłam: do klasy Testy.java dodałam testy metod obliczeniowych, uzupełniłam plik TESTY.md
- Odkryłam: przy testowaniu PIT szczególnie ważne są przypadki, w których podstawa opodatkowania po odjęciu kosztów kończy się na 50 groszach. Taki przypadek pozwala sprawdzić czy zaokrąglanie do pełnych złotych działa prawidłowo
- Problem / pytanie: pojawiła się trudność z uzyskaniem zgodności między ręcznymi obliczeniami a wynikami testów przy zaokrąglaniu
- Następny krok: sprawdzenie wyników programu na danych kontrolnych


## 2026-12-31
- Zrobiłam: przygotowałam ręczne obliczenia dla pracowników z pliku probka_reczna.csv i porównałam je z wynikami programu, uzupełniłam dokumentację projektu
- Odkryłam: porównanie pracowników pozwala sprawdzić nie tylko obliczenia, ale też to, czy program prawidłowo rozpoznaje rodzaj umowy, format daty i kwotę brutto
- Problem / pytanie: dopilnowanie, żeby dokumentacja była kompletna
- Następny krok: wykonanie końcowej kontroli projektu
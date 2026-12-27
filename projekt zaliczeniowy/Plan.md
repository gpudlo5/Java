# PLAN – Projekt T09: Lista płac

## 1. Cel projektu

Celem projektu jest stworzenie programu w języku Java, który oblicza wynagrodzenia pracowników firmy oraz całkowity koszt zatrudnienia zespołu.

Program będzie odczytywał dane pracowników z pliku CSV, sprawdzał ich poprawność, wykonywał obliczenia i zapisywał wyniki do plików.

## 2. Zakres funkcjonalności

Program będzie:
- odczytywał dane pracowników z pliku CSV,
- normalizował dane, w tym rodzaje umów, daty i kwoty,
- sprawdzał poprawność rekordów,
- odrzucał nieprawidłowe dane z podaniem przyczyny,
- obliczał składki społeczne i zdrowotne,
- obliczał zaliczki na podatek dochodowy,
- uwzględniał ulgę dla osób poniżej 26. roku życia,
- obliczał wynagrodzenie netto,
- obliczał koszt pracodawcy,
- tworzył podsumowanie kosztów i wynagrodzeń.

## 3. Plan implementacji

1. Zapoznanie się z danymi wejściowymi i wymaganiami projektu.
2. Przygotowanie dokumentacji i struktury katalogów.
3. Implementacja metod obliczeniowych w klasie `Reguly`.
4. Implementacja odczytu i zapisu plików CSV w klasie `Csv`.
5. Implementacja głównego przebiegu programu w klasie `Projekt`.
6. Przygotowanie testów poprawności obliczeń i walidacji danych.
7. Uruchomienie programu na danych wejściowych.
8. Porównanie wyników z punktami kontrolnymi.
9. Przygotowanie ręcznych obliczeń dla sześciu wskazanych pracowników.
10. Końcowa weryfikacja projektu i dokumentacji.

## 4. Podział odpowiedzialności klas

- `Projekt` – sterowanie przebiegiem programu i przetwarzaniem danych.
- `Reguly` – obliczenia wynagrodzeń, składek i kosztów pracodawcy.
- `Csv` – odczyt danych wejściowych i zapis wyników.

## 5. Testowanie

Testy obejmą:
- poprawność obliczeń dla różnych rodzajów umów,
- zaokrąglanie kwot,
- ulgę dla osób poniżej 26 lat,
- nieprawidłowe rodzaje umów,
- nieprawidłowe kwoty brutto,
- nieprawidłowe daty urodzenia,
- poprawność plików wynikowych,
- zgodność podsumowania z punktami kontrolnymi.

## 6. Narzędzia

- Java 21,
- Visual Studio Code,
- Git,
- GitHub.

## 7. Organizacja pracy

Prace będą wykonywane etapami. Po zakończeniu kolejnych części projektu będą zapisywane zmiany w repozytorium GitHub. Postępy, testy i wykorzystanie narzędzi AI będą dokumentowane na bieżąco.
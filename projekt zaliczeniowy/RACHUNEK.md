# Rachunek ręczny: próbka z dane/probka_reczna.csv

Dla każdego z 6 identyfikatorów: co jest w pliku (dosłownie), co z tym zrobił program i dlaczego, wynik policzony ręcznie,
wynik programu, czy się zgadzają. Część identyfikatorów dotyczy wierszy z problemami w danych.

## (identyfikator)
- W pliku: …
- Co zrobił program i dlaczego: …
- Rachunek ręczny: …
- Wynik programu: …
- Zgodne: tak / nie (jeśli nie: dlaczego)



## P9070
- W pliku: P9707; Jankowski Joanna; Magazyn; uop; 8155.72; 1970-06-08
- Co zrobił program i dlaczego: umowa UoP, policzył normalnie, bez ulgi (urodzona przed 31.01.2000)
- Rachunek ręczny: 
składki 8155,72 * 13,71% = 1118,15; zdrowotna (8155,72 − 1118,15) * 9% = 633,38;
podstawa 8155,72 − 1118,15 − 250 = 6787,57 -> 6788; zaliczka 6788 * 12% − 300 = 514,56 -> 515;
netto 8155,72 − 1118,15 − 633,38 − 515 = 5889,19; koszt 8155,72 * 120,48% = 9826,01
- Wynik programu: P9707; 1118.15; 633.38; 515.00; 5889.19; 9826.01
- Zgodne: tak


## P5353
- W pliku: P5353; Mazur Adam;	Transport;	umowa o pracę;	16304.17;	1993-07-09
- Co zrobił program i dlaczego: umowa „umowa o pracę” -> UoP; bez ulgi (data nie jest po 31.01.2000)
- Rachunek ręczny:
składki 16304,17 * 13,71% = 2235,30
zdrowotna (16304,17 − 2235,30) * 9% = 1266,20
podstawa 16304,17 − 2235,30 − 250 = 13818,87 -> 13819
zaliczka 13819 * 12% − 300 = 1358,28 -> 1358
netto 16304,17 − 2235,30 − 1266,20 − 1358 = 11444,67
koszt 16304,17 + 16304,17 * 20,48% = 19643,26
- Wynik programu: P5353;	2235.30;	1266.20;	1358.00;	11444.67;	19643.26
- Zgodne: tak


## P6627
- W pliku: P6627;	Kwiatkowski Jan;	Biuro;	UZ;	762559;	10.04.1989
- Co zrobił program i dlaczego: umowa „UZ” -> UZ; brutto bez kropki, więc grosze: 762559 / 100 = 7625,59; data w formacie DD.MM.RRRR (10.04.1989); bez ulgi (data nie jest po 31.01.2000)
- Rachunek ręczny:
składki 7625,59 * 11,26% = 858,64
zdrowotna (7625,59 − 858,64) * 9% = 609,03
koszty 20% * (7625,59 − 858,64) = 1353,39
podstawa 7625,59 − 858,64 − 1353,39 = 5413,56 -> 5414
zaliczka 5414 * 12% = 649,68 -> 650
netto 7625,59 − 858,64 − 609,03 − 650 = 5507,92
koszt 7625,59 + 7625,59 * 20,48% = 9187,31
- Wynik programu: P6627;	858.64;	609.03;	650.00;	5507.92;	9187.31
- Zgodne: tak


## P3048
- W pliku: P3048;	Szymański Anna;	Magazyn;	UoP;	21609.86;	1985-11-14
- Co zrobił program i dlaczego: umowa „UoP” -> UoP; bez ulgi (data nie jest po 31.01.2000)
- Rachunek ręczny: 
składki 21609,86 * 13,71% = 2962,71
zdrowotna (21609,86 − 2962,71) * 9% = 1678,24
podstawa 21609,86 − 2962,71 − 250 = 18397,15 -> 18397
zaliczka 18397 * 12% − 300 = 1907,64 -> 1908
netto 21609,86 − 2962,71 − 1678,24 − 1908 = 15060,91
koszt 21609,86 + 21609,86 * 20,48% = 26035,56
- Wynik programu: P3048;	2962.71;	1678.24;	1908.00;	15060.91;	26035.56
- Zgodne: tak


## P9697
- W pliku: P9697;	Jankowski Marek;	IT;	UoP;	5471.51;	1988-09-07
- Co zrobił program i dlaczego: umowa „UoP” -> UoP; bez ulgi (data nie jest po 31.01.2000)
- Rachunek ręczny: 
składki 5471,51 * 13,71% = 750,14
zdrowotna (5471,51 − 750,14) * 9% = 424,92
podstawa 5471,51 − 750,14 − 250 = 4471,37 -> 4471
zaliczka 4471 * 12% − 300 = 236,52 -> 237
netto 5471,51 − 750,14 − 424,92 − 237 = 4059,45
koszt 5471,51 + 5471,51 * 20,48% = 6592,08
- Wynik programu: P9697;	750.14;	424.92;	237.00;	4059.45;	6592.08
- Zgodne: tak



## P8289
- W pliku: P8289;	Wójcik Anna;	Magazyn;	UoP;	19863.29;	1963-03-28
- Co zrobił program i dlaczego: umowa „UoP” -> UoP; bez ulgi (data nie jest po 31.01.2000)
- Rachunek ręczny: 
składki 19863,29 * 13,71% = 2723,26
zdrowotna (19863,29 − 2723,26) * 9% = 1542,60
podstawa 19863,29 − 2723,26 − 250 = 16890,03 -> 16890
zaliczka 16890 * 12% − 300 = 1726,80 -> 1727
netto 19863,29 − 2723,26 − 1542,60 − 1727 = 13870,43
koszt 19863,29 + 19863,29 * 20,48% = 23931,29
- Wynik programu: P8289;	2723.26;	1542.60;	1727.00;	13870.43;	23931.29
- Zgodne: tak


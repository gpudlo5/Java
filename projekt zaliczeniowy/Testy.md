# Testy z rachunkiem ręcznym

| nr | metoda i dane wejściowe | rachunek ręczny | oczekiwane | co sprawdza |
|---|---|---|---|---|

| 1 | skladkiSpoleczne(5000, "UoP") | 5000 * 13,71% = 685,50 | 685.50 | stawka składek dla umowy o pracę |

| 2 | skladkiSpoleczne(5000, "UZ") | 5000 * 11,26% = 563,00 | 563.00 | stawka składek dla zlecenia |

| 3 | skladkiSpoleczne(1.01, "UoP") | 1,01 * 13,71% = 0,138471 | 0.14 | zaokrąglenie składek do grosza |

| 4 | zdrowotna(5000, 685.50) | (5000 − 685,50) * 9% = 388,305 | 388.31 | składka zdrowotna liczona po odjęciu społecznych |

| 5 | zaliczkaPit(5000, 685.50, "UoP", false) | 5000 − 685,50 − 250 = 4064,50; 4065 * 12% − 300 = 187,80 | 188 | zaliczka dla umowy o pracę |

| 6 | zaliczkaPit(5000, 563.00, "UZ", false) | 4437 − 20% (887,40) = 3549,60; 3550 * 12% = 426 | 426 | zaliczka dla zlecenia |

| 7 | zaliczkaPit(5000, 685.50, "UoP", true) | poniżej 26 lat: zaliczka 0 | 0 | ulga przy umowie o pracę |

| 8 | zaliczkaPit(5000, 563.00, "UZ", true) | poniżej 26 lat: zaliczka 0 | 0 | ulga przy zleceniu |

| 9 | zaliczkaPit(1000, 137.10, "UoP", false) | 612,90; 613 * 12% − 300 = −226,44 | 0 | zaliczka nie może być ujemna |

| 10 | kosztPracodawcy(5000) | 5000 + 5000 * 20,48% = 6024,00 | 6024.00 | koszt pracodawcy |

| 11 | kosztPracodawcy(100.01) | 100,01 + 20,482048 = 120,492048 | 120.49 | zaokrąglenie kosztu do grosza |

| 12 | skladkiSpoleczne(8155.72, "UoP") | 8155,72 * 13,71% = 1118,149212 | 1118.15 | składki osoby P9707 z próbki |

| 13 | zdrowotna(8155.72, 1118.15) | 7037,57 * 9% = 633,3813 | 633.38 | zdrowotna osoby P9707 |

| 14 | zaliczkaPit(8155.72, 1118.15, "UoP", false) | 6787,57; 6788 * 12% − 300 = 514,56 | 515 | zaliczka osoby P9707 |

| 15 | zaliczkaPit(4002.98, 548.81, "UoP", false) | 3204,17; 3204 * 12% − 300 = 84,48 | 84 | podstawa zaokrąglana w dół |

| 16 | zaliczkaPit(4008.19, 451.32, "UZ", false) | 3556,87 − 711,37 = 2845,50; 2846 × 12% = 341,52 | 342 | podstawa zaokrąglana w górę |

| 17 | zaliczkaPit(1027.57, 115.70, "UZ", false) | 911,87 − 182,37 = 729,50; 730 * 12% = 87,60 | 88 | dokładnie 50 groszy, tu był błąd |

| 18 | ujednolicUmowe("UoD") == null | UoD to ani UoP, ani UZ | true | nieznana umowa jest odrzucana |

| 19 | ujednolicUmowe("Zlecenie") | zlecenie = UZ | UZ | inny zapis tej samej umowy |

| 20 | przeczytajBrutto("506303") | brak kropki: 506303 / 100 | 5063.03 | zamiana groszy na złote |

| 21 | przeczytajBrutto("0.00") | jest kropka, więc bez dzielenia: 0 | 0.0 | zero, które program potem odrzuca |

| 22 | maUlge(31.01.2000) | ta data nie jest po 31.01.2000 | false | granica ulgi: na progu |

| 23 | maUlge(01.02.2000) | dzień po progu | true | granica ulgi: tuż nad progiem |

| 24 | zaMlody(31.01.2011) | ta data nie jest po 31.01.2011 | false | granica wieku: na progu, przyjęty |

| 25 | zaMlody(01.02.2011) | dzień po progu | true | granica wieku: odrzucony |
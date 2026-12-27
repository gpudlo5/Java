/**
 * Reguły biznesowe tematu T09. Sygnatury metod są ustalone w karcie tematu: NIE zmieniaj nazw,
 * typów parametrów ani typów wyników. Możesz dodać własne metody prywatne (private static ...).
 * Prowadzący uruchamia na tych metodach własne testy i podmienia ten plik na wersje z błędami,
 * żeby sprawdzić, czy Twoje testy (Testy.java) te błędy wykrywają.
 */
public class Reguly {

    static double skladkiSpoleczne(double brutto, String umowa) {
        // TODO: umowa "UoP" albo "UZ"; do grosza
        throw new UnsupportedOperationException("do napisania");
    }

    static double zdrowotna(double brutto, double skladki) {
        // TODO: 9% × (brutto − składki), do grosza
        throw new UnsupportedOperationException("do napisania");
    }

    static double zaliczkaPit(double brutto, double skladki, String umowa, boolean ponizej26) {
        // TODO: zaliczka w pełnych złotych
        throw new UnsupportedOperationException("do napisania");
    }

    static double kosztPracodawcy(double brutto) {
        // TODO: brutto + 20,48% brutto
        throw new UnsupportedOperationException("do napisania");
    }
}

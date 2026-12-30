public class Reguly {

    private static double zaokraglijDoGroszy(double kwota) {
        return Math.round(kwota * 100.0) / 100.0;
    }

    static double skladkiSpoleczne(double brutto, String umowa) {

        if ("UoP".equals(umowa)) {
            return zaokraglijDoGroszy(brutto * 0.1371);
        }

        if ("UZ".equals(umowa)) {
            return zaokraglijDoGroszy(brutto * 0.1126);
        }

        throw new IllegalArgumentException("Nieprawidłowy rodzaj umowy: " + umowa);
    }

    static double zdrowotna(double brutto, double skladki) {
        return zaokraglijDoGroszy((brutto - skladki) * 0.09);
    }

    static double zaliczkaPit(double brutto, double skladki,
                              String umowa, boolean ponizej26) {

        if (ponizej26) {
            return 0.0;
        }

        double kosztyUzyskania;

        if ("UoP".equals(umowa)) {
            kosztyUzyskania = 250.0;
        } else if ("UZ".equals(umowa)) {
            kosztyUzyskania =
                    zaokraglijDoGroszy((brutto - skladki) * 0.20);
        } else {
            throw new IllegalArgumentException(
                    "Nieprawidłowy rodzaj umowy: " + umowa);
        }

        double podstawa = zaokraglijDoGroszy(brutto - skladki - kosztyUzyskania);

        podstawa = Math.max(0, Math.round(podstawa));

        double kwotaZmniejszajaca;

        if ("UoP".equals(umowa)) {
            kwotaZmniejszajaca = 300.0;
        } else {
            kwotaZmniejszajaca = 0.0;
        }

        double pit = podstawa * 0.12 - kwotaZmniejszajaca;

        return Math.max(0, Math.round(pit));
    }

    static double kosztPracodawcy(double brutto) {
        return zaokraglijDoGroszy(brutto * 1.2048);
    }
}

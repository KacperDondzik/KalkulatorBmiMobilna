package com.example.kalkulatorbmibmr;

import java.util.Locale;

public class KalkulatorZdrowotny {
    public enum Plec {
        MEZCZYZNA,
        KOBIETA
    }

    private final double wagaKg;
    private final double wzrostCm;
    private final int wiek;
    private final Plec plec;
    private final double wspolczynnikAktywnosci;

    public KalkulatorZdrowotny(double wagaKg, double wzrostCm, int wiek, Plec plec, double wspolczynnikAktywnosci) {
        if (wagaKg < 1.0 || wagaKg > 300.0) {
            throw new IllegalArgumentException("Waga musi być w przedziale 1–300 kg.");
        }
        if (wzrostCm < 50.0 || wzrostCm > 250.0) {
            throw new IllegalArgumentException("Wzrost musi być w przedziale 50–250 cm.");
        }
        if (wiek < 1 || wiek > 120) {
            throw new IllegalArgumentException("Wiek musi być w przedziale 1–120 lat.");
        }

        this.wagaKg = wagaKg;
        this.wzrostCm = wzrostCm;
        this.wiek = wiek;
        this.plec = plec;
        this.wspolczynnikAktywnosci = wspolczynnikAktywnosci;
    }

    public double obliczBmi() {
        double wzrostMetry = wzrostCm / 100.0;
        return wagaKg / (wzrostMetry * wzrostMetry);
    }

    public String pobierzKategorieBmi() {
        double bmi = obliczBmi();
        if (bmi < 18.5) {
            return "Niedowaga";
        }
        if (bmi < 25.0) {
            return "Waga prawidłowa";
        }
        if (bmi < 30.0) {
            return "Nadwaga";
        }
        return "Otyłość";
    }

    public double obliczBmr() {
        double baza = 10.0 * wagaKg + 6.25 * wzrostCm - 5.0 * wiek;
        return plec == Plec.MEZCZYZNA ? baza + 5.0 : baza - 161.0;
    }

    public double obliczCpm() {
        return obliczBmr() * wspolczynnikAktywnosci;
    }

    public String sformatujWynikMobilny() {
        return String.format(
                Locale.US,
                "BMI: %.2f (%s)\nZapotrzebowanie (CPM): %.0f kcal/dzień",
                obliczBmi(),
                pobierzKategorieBmi(),
                obliczCpm()
        );
    }
}
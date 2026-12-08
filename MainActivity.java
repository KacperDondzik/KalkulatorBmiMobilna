package com.example.kalkulatorbmibmr;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etWaga;
    private EditText etWzrost;
    private EditText etWiek;
    private RadioGroup rgPlec;
    private RadioGroup rgAktywnosc;
    private TextView tvWynik;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etWaga = findViewById(R.id.etWaga);
        etWzrost = findViewById(R.id.etWzrost);
        etWiek = findViewById(R.id.etWiek);
        rgPlec = findViewById(R.id.rgPlec);
        rgAktywnosc = findViewById(R.id.rgAktywnosc);
        tvWynik = findViewById(R.id.tvWynik);
        Button btnOblicz = findViewById(R.id.btnOblicz);

        btnOblicz.setOnClickListener(v -> obliczWskazniki());
    }

    private void obliczWskazniki() {
        String wagaStr = etWaga.getText().toString().trim().replace(',', '.');
        String wzrostStr = etWzrost.getText().toString().trim().replace(',', '.');
        String wiekStr = etWiek.getText().toString().trim();

        double waga;
        double wzrost;
        int wiek;

        try {
            waga = Double.parseDouble(wagaStr);
            wzrost = Double.parseDouble(wzrostStr);
            wiek = Integer.parseInt(wiekStr);
        } catch (NumberFormatException e) {
            pokazBlad("Wpisz poprawne liczby dla wagi, wzrostu i wieku.");
            return;
        }

        KalkulatorZdrowotny.Plec plec = (rgPlec.getCheckedRadioButtonId() == R.id.rbKobieta)
                ? KalkulatorZdrowotny.Plec.KOBIETA
                : KalkulatorZdrowotny.Plec.MEZCZYZNA;

        double aktywnosc = 1.4;
        int checkedAktywnoscId = rgAktywnosc.getCheckedRadioButtonId();
        if (checkedAktywnoscId == R.id.rbSiedzacy) {
            aktywnosc = 1.2;
        } else if (checkedAktywnoscId == R.id.rbAktywny) {
            aktywnosc = 1.6;
        }

        try {
            KalkulatorZdrowotny kalkulator = new KalkulatorZdrowotny(waga, wzrost, wiek, plec, aktywnosc);
            tvWynik.setTextColor(Color.parseColor("#15803D"));
            tvWynik.setBackgroundColor(Color.parseColor("#DCFCE7"));
            tvWynik.setText(kalkulator.sformatujWynikMobilny());
        } catch (IllegalArgumentException ex) {
            pokazBlad(ex.getMessage());
        }
    }

    private void pokazBlad(String komunikat) {
        tvWynik.setTextColor(Color.parseColor("#B91C1C"));
        tvWynik.setBackgroundColor(Color.parseColor("#FEE2E2"));
        tvWynik.setText(komunikat);
    }
}
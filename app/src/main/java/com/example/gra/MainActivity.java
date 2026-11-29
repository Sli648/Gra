package com.example.gra;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView[] kosciViews = new ImageView[5];
    private int[] obrazkiKosci = {
            R.drawable.k1,
            R.drawable.k2,
            R.drawable.k3,
            R.drawable.k4,
            R.drawable.k5,
            R.drawable.k6
    };

    private TextView tvWynikLosowania;
    private TextView tvWynikGry;
    private int wynikGry = 0;
    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        kosciViews[0] = findViewById(R.id.imgKosc1);
        kosciViews[1] = findViewById(R.id.imgKosc2);
        kosciViews[2] = findViewById(R.id.imgKosc3);
        kosciViews[3] = findViewById(R.id.imgKosc4);
        kosciViews[4] = findViewById(R.id.imgKosc5);

        tvWynikLosowania = findViewById(R.id.tvWynikLosowania);
        tvWynikGry = findViewById(R.id.tvWynikGry);

        Button btnRzuc = findViewById(R.id.btnRzuc);
        Button btnReset = findViewById(R.id.btnReset);

        btnRzuc.setOnClickListener(v -> rzucKoscmi());
        btnReset.setOnClickListener(v -> resetujGre());
    }

    private void rzucKoscmi() {
        int[] wynikiRzutu = new int[5];
        int[] licznikScianek = new int[7]; // indeksy 1..6

        for (int i = 0; i < 5; i++) {
            int wylosowana = random.nextInt(6) + 1; // liczby 1..6
            wynikiRzutu[i] = wylosowana;
            licznikScianek[wylosowana]++;
            kosciViews[i].setImageResource(obrazkiKosci[wylosowana - 1]);
        }

        int punktyZaRzut = 0;
        for (int scianka = 1; scianka <= 6; scianka++) {
            if (licznikScianek[scianka] >= 2) {
                punktyZaRzut += scianka * licznikScianek[scianka];
            }
        }

        wynikGry += punktyZaRzut;

        tvWynikLosowania.setText("Wynik tego losowania: " + punktyZaRzut);
        tvWynikGry.setText("Wynik gry: " + wynikGry);
    }

    private void resetujGre() {
        wynikGry = 0;
        tvWynikLosowania.setText("Wynik tego losowania: 0");
        tvWynikGry.setText("Wynik gry: 0");

        for (int i = 0; i < 5; i++) {
            kosciViews[i].setImageResource(R.drawable.question);
        }
    }
}
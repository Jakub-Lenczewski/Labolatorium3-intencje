package com.example.main;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private Button przyciskPokazOsobe;
    private Button przyciskOtworzStrone;
    private Button przyciskPokazLokalizacje;
    private TextView wprowadzAdresStrony;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        przyciskPokazOsobe = findViewById(R.id.przyciskPokazOsobe);
        przyciskOtworzStrone = findViewById(R.id.przyciskOtworzStrone);
        przyciskPokazLokalizacje = findViewById(R.id.przyciskPokazLokalizacje);
        wprowadzAdresStrony = findViewById(R.id.wprowadzAdresStrony);

        przyciskPokazOsobe.setOnClickListener(v -> uruchomAktywnoscOsoby());
        przyciskOtworzStrone.setOnClickListener(v -> uruchomPrzegladarke());
        przyciskPokazLokalizacje.setOnClickListener(v -> uruchomGPS());
    }

    private void uruchomAktywnoscOsoby() {
        Intent zamiarOsoby = new Intent(this, Wyswietl_Imie_Nazwisko.class);
        startActivity(zamiarOsoby);
    }

    private void uruchomPrzegladarke() {
        String adres = wprowadzAdresStrony.getText().toString();
        Intent ekranPrzegladarki = new Intent(this, Wyszukiwanie.class);
        ekranPrzegladarki.putExtra("web_address", adres);
        startActivity(ekranPrzegladarki);
    }

    private void uruchomGPS() {
        Intent zamiarGeo = new Intent(this, PozycjaGPS.class);
        startActivity(zamiarGeo);
    }
}
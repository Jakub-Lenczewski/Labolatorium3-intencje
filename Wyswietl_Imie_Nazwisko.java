package com.example.main;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Wyswietl_Imie_Nazwisko extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_imie);

        Button przyciskPowrot = findViewById(R.id.przyciskPowrot);
        przyciskPowrot.setOnClickListener(v -> finish());
    }
}
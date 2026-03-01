package com.example.main;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class Wyszukiwanie extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String otrzymanyAdres = getIntent().getStringExtra("web_address");

        Intent zamiarPrzegladarki = new Intent(
                Intent.ACTION_VIEW,
                Uri.parse(otrzymanyAdres)
        );

        startActivity(zamiarPrzegladarki);
        finish();
    }
}
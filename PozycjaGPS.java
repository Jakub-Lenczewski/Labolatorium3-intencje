package com.example.main;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

public class PozycjaGPS extends AppCompatActivity {

    private Button przyciskStartGPS;
    private Button przyciskStopGPS;
    private TextView tekstSzerokosc;
    private TextView tekstDlugosc;
    private LocationManager menedzerGPS;
    private LocationListener sluchaczLokalizacji;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pozycja_gps);

        przyciskStartGPS = findViewById(R.id.przyciskStartGPS);
        przyciskStopGPS = findViewById(R.id.przyciskStopGPS);
        tekstSzerokosc = findViewById(R.id.tekstSzerokosc);
        tekstDlugosc = findViewById(R.id.tekstDlugosc);

        przyciskStopGPS.setEnabled(false);

        menedzerGPS = (LocationManager) getSystemService(LOCATION_SERVICE);
        zainicjujSluchacza();

        przyciskStartGPS.setOnClickListener(v -> rozpocznijNasluchiwanieGPS());
        przyciskStopGPS.setOnClickListener(v -> zatrzymajNasluchiwanieGPS());
    }

    private void zainicjujSluchacza() {
        sluchaczLokalizacji = new LocationListener() {
            @Override
            public void onLocationChanged(Location lokalizacja) {
                tekstSzerokosc.setText("Szerokość: " + lokalizacja.getLatitude());
                tekstDlugosc.setText("Długość: " + lokalizacja.getLongitude());
            }
        };
    }

    private void rozpocznijNasluchiwanieGPS() {
        przyciskStartGPS.setEnabled(false);
        przyciskStopGPS.setEnabled(true);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    100
            );
            return;
        }

        menedzerGPS.requestLocationUpdates(
                LocationManager.GPS_PROVIDER,
                1000,
                1,
                sluchaczLokalizacji
        );
    }

    private void zatrzymajNasluchiwanieGPS() {
        przyciskStartGPS.setEnabled(true);
        przyciskStopGPS.setEnabled(false);
        menedzerGPS.removeUpdates(sluchaczLokalizacji);
    }
}
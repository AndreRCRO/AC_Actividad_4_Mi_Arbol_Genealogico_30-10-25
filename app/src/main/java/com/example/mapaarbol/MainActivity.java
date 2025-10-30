package com.example.mapaarbol;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap myMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        myMap = googleMap;
        LatLng santaCruz = new LatLng(-17.7833, -63.1821);
        LatLng casaPadre = new LatLng(-17.742202, -63.157025);
        LatLng casaAbuela = new LatLng(-17.729623, -63.143710);
        LatLng casaMadre = new LatLng(-17.756014, -63.166594);
        LatLng casaTiaSilvia = new LatLng(-16.541620, -68.084060);
        LatLng casaTioRudy = new LatLng(-17.758102, -63.118718);
        LatLng casaTioCarlos = new LatLng(-17.808677, -63.169242);
        LatLng casaAbuelaLucy = new LatLng(-17.802017, -63.166238);
        LatLng casaTioWalter = new LatLng(37.408855, -5.980998);


        myMap.moveCamera(CameraUpdateFactory.newLatLng(santaCruz));

        //:D
        MarkerOptions Padre = new MarkerOptions().position(casaPadre).title("Casa Padre");
        Padre.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_CYAN));
        myMap.addMarker(Padre);

        //:D
        MarkerOptions abuela = new MarkerOptions().position(casaAbuela).title("Casa Abuela Agustina");
        abuela.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE));
        myMap.addMarker(abuela);

        //:D
        MarkerOptions tiaSilvia = new MarkerOptions().position(casaTiaSilvia).title("Casa Tia Silvia");
        tiaSilvia.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN));
        myMap.addMarker(tiaSilvia);

        //:D
        MarkerOptions TioRudy = new MarkerOptions().position(casaTioRudy).title("Casa Tio Rudy");
        TioRudy.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_MAGENTA));
        myMap.addMarker(TioRudy);

        //:D
        MarkerOptions Madre = new MarkerOptions().position(casaMadre).title("Casa Madre");
        Madre.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_YELLOW));
        myMap.addMarker(Madre);

        //:D
        MarkerOptions TioCarlos = new MarkerOptions().position(casaTioCarlos).title("Casa Tio Carlos");
        TioCarlos.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED));
        myMap.addMarker(TioCarlos);

        //:D
        MarkerOptions AbuelaLucy = new MarkerOptions().position(casaAbuelaLucy).title("Casa Abuela Lucy");
        AbuelaLucy.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ROSE));
        myMap.addMarker(AbuelaLucy);

        //:D
        MarkerOptions TioWalter = new MarkerOptions().position(casaTioWalter).title("Casa Tio Walter");
        TioWalter.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ORANGE));
        myMap.addMarker(TioWalter);

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }
}
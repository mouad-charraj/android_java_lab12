package com.example.lab12;

// Réalisé par CHARRAJ Mouad aka ZERO-XR7

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationProvider;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private static final int REQ_LOC_mouad = 100;

    private TextView tvLat_mouad, tvLon_mouad;
    private RequestQueue requestQueue_mouad;
    private LocationManager locationManager_mouad;

    // Remplacer par l’IP du PC serveur (même Wi-Fi)
    private final String insertUrl_mouad = "http://10.0.2.2/localisation/createPosition.php";

    @Override
    protected void onCreate(Bundle savedInstanceState_mouad) {
        super.onCreate(savedInstanceState_mouad);
        setContentView(R.layout.activity_main);

        tvLat_mouad = findViewById(R.id.tvLat);
        tvLon_mouad = findViewById(R.id.tvLon);
        Button btnMap_mouad = findViewById(R.id.btnMap);

        requestQueue_mouad = Volley.newRequestQueue(getApplicationContext());
        locationManager_mouad = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        btnMap_mouad.setOnClickListener(v_mouad -> startActivity(new Intent(this, MapsActivity.class)));

        askLocationPermissionAndStart_mouad();
    }

    private void askLocationPermissionAndStart_mouad() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    REQ_LOC_mouad);
        } else {
            startGpsUpdates_mouad();
        }
    }

    @SuppressLint("MissingPermission")
    private void startGpsUpdates_mouad() {
        String provider_mouad = null;

        if (locationManager_mouad.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
            provider_mouad = LocationManager.GPS_PROVIDER;
        } else if (locationManager_mouad.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) {
            provider_mouad = LocationManager.NETWORK_PROVIDER;
        } else {
            Toast.makeText(this, "Fournisseur introuvable. Veuillez activer le GPS.", Toast.LENGTH_LONG).show();
            Intent intent_mouad = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
            startActivity(intent_mouad);
            return;
        }

        locationManager_mouad.requestLocationUpdates(
                provider_mouad,
                60000,
                150,
                new LocationListener() {

                    @Override
                    public void onLocationChanged(@NonNull Location location_mouad) {
                        double lat_mouad = location_mouad.getLatitude();
                        double lon_mouad = location_mouad.getLongitude();
                        double alt_mouad = location_mouad.getAltitude();
                        float acc_mouad = location_mouad.getAccuracy();

                        tvLat_mouad.setText("Latitude: " + lat_mouad);
                        tvLon_mouad.setText("Longitude: " + lon_mouad);

                        String msg_mouad = String.format(
                                getResources().getString(R.string.new_location),
                                lat_mouad, lon_mouad, alt_mouad, acc_mouad
                        );

                        addPosition_mouad(lat_mouad, lon_mouad);
                        Toast.makeText(getApplicationContext(), msg_mouad, Toast.LENGTH_LONG).show();
                    }

                    @Override
                    public void onStatusChanged(String provider_mouad, int status_mouad, Bundle extras_mouad) {
                        String newStatus_mouad;
                        switch (status_mouad) {
                            case LocationProvider.OUT_OF_SERVICE: newStatus_mouad = "OUT_OF_SERVICE"; break;
                            case LocationProvider.TEMPORARILY_UNAVAILABLE: newStatus_mouad = "TEMPORARILY_UNAVAILABLE"; break;
                            case LocationProvider.AVAILABLE: newStatus_mouad = "AVAILABLE"; break;
                            default: newStatus_mouad = "UNKNOWN";
                        }
                        String msg_mouad = String.format(
                                getResources().getString(R.string.provider_new_status),
                                provider_mouad, newStatus_mouad
                        );
                        Toast.makeText(getApplicationContext(), msg_mouad, Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onProviderEnabled(@NonNull String provider_mouad) {
                        String msg_mouad = String.format(getResources().getString(R.string.provider_enabled), provider_mouad);
                        Toast.makeText(getApplicationContext(), msg_mouad, Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onProviderDisabled(@NonNull String provider_mouad) {
                        String msg_mouad = String.format(getResources().getString(R.string.provider_disabled), provider_mouad);
                        Toast.makeText(getApplicationContext(), msg_mouad, Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }

    private void addPosition_mouad(final double lat_mouad, final double lon_mouad) {
        StringRequest request_mouad = new StringRequest(
                Request.Method.POST,
                insertUrl_mouad,
                response_mouad -> {
                    // La réponse JSON peut être loggée si besoin
                },
                (VolleyError error_mouad) -> Toast.makeText(getApplicationContext(),
                        "Erreur réseau: " + error_mouad.getMessage(),
                        Toast.LENGTH_SHORT).show()
        ) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                HashMap<String, String> params_mouad = new HashMap<>();

                SimpleDateFormat sdf_mouad = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

                params_mouad.put("latitude", String.valueOf(lat_mouad));
                params_mouad.put("longitude", String.valueOf(lon_mouad));
                params_mouad.put("date", sdf_mouad.format(new Date()));
                params_mouad.put("imei", getDeviceIdentifier_mouad());

                return params_mouad;
            }
        };

        requestQueue_mouad.add(request_mouad);
    }

    private String getDeviceIdentifier_mouad() {
        String androidId_mouad = Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID);
        if (androidId_mouad != null && !androidId_mouad.trim().isEmpty()) return androidId_mouad;

        try {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_PHONE_STATE)
                    == PackageManager.PERMISSION_GRANTED) {
                TelephonyManager tm_mouad = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);
                if (tm_mouad != null) {
                    String id_mouad = tm_mouad.getDeviceId();
                    if (id_mouad != null && !id_mouad.trim().isEmpty()) return id_mouad;
                }
            }
        } catch (Exception ignored) {}

        return "UNKNOWN_DEVICE";
    }

    @Override
    public void onRequestPermissionsResult(int requestCode_mouad, @NonNull String[] permissions_mouad, @NonNull int[] grantResults_mouad) {
        super.onRequestPermissionsResult(requestCode_mouad, permissions_mouad, grantResults_mouad);
        if (requestCode_mouad == REQ_LOC_mouad && grantResults_mouad.length > 0 && grantResults_mouad[0] == PackageManager.PERMISSION_GRANTED) {
            startGpsUpdates_mouad();
        } else {
            Toast.makeText(this, "Permission localisation refusée", Toast.LENGTH_LONG).show();
        }
    }
}
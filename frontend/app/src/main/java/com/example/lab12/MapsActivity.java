package com.example.lab12;

// Réalisé par CHARRAJ Mouad aka ZERO-XR7

import android.content.Context;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

import java.util.ArrayList;

public class MapsActivity extends AppCompatActivity {

    private MapView mapView_mouad;
    private RequestQueue requestQueue_mouad;

    // Remplacer par l’IP du PC serveur (même Wi-Fi)
    private final String showUrl_mouad = "http://10.0.2.2/localisation/showPositions.php";

    @Override
    protected void onCreate(Bundle savedInstanceState_mouad) {
        super.onCreate(savedInstanceState_mouad);

        // Charger la configuration osmdroid
        Context ctx_mouad = getApplicationContext();
        Configuration.getInstance().load(ctx_mouad, PreferenceManager.getDefaultSharedPreferences(ctx_mouad));

        setContentView(R.layout.activity_maps);

        mapView_mouad = findViewById(R.id.mapview);
        mapView_mouad.setTileSource(TileSourceFactory.MAPNIK);
        mapView_mouad.setBuiltInZoomControls(true);
        mapView_mouad.setMultiTouchControls(true);

        requestQueue_mouad = Volley.newRequestQueue(ctx_mouad);

        setUpMap_mouad();
    }

    private void setUpMap_mouad() {
        JsonObjectRequest jsonObjectRequest_mouad = new JsonObjectRequest(
                Request.Method.POST,
                showUrl_mouad,
                null,
                response_mouad -> {
                    try {
                        JSONArray positions_mouad = response_mouad.getJSONArray("positions");
                        if (positions_mouad.length() == 0) {
                            Toast.makeText(getApplicationContext(), "Aucune position trouvée", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        ArrayList<GeoPoint> points_mouad = new ArrayList<>();

                        for (int i_mouad = 0; i_mouad < positions_mouad.length(); i_mouad++) {
                            JSONObject position_mouad = positions_mouad.getJSONObject(i_mouad);
                            double lat_mouad = position_mouad.getDouble("latitude");
                            double lon_mouad = position_mouad.getDouble("longitude");
                            String date_mouad = position_mouad.optString("date", "N/A");
                            String imei_mouad = position_mouad.optString("imei", "N/A");

                            GeoPoint geoPoint_mouad = new GeoPoint(lat_mouad, lon_mouad);
                            points_mouad.add(geoPoint_mouad);

                            Marker marker_mouad = new Marker(mapView_mouad);
                            marker_mouad.setPosition(geoPoint_mouad);
                            marker_mouad.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
                            marker_mouad.setTitle("IMEI: " + imei_mouad);
                            marker_mouad.setSubDescription("Date: " + date_mouad);
                            mapView_mouad.getOverlays().add(marker_mouad);
                        }

                        // Centrer la carte sur le dernier point enregistré
                        if (!points_mouad.isEmpty()) {
                            IMapController mapController_mouad = mapView_mouad.getController();
                            mapController_mouad.setZoom(15.0);
                            mapController_mouad.setCenter(points_mouad.get(points_mouad.size() - 1));
                        }

                        mapView_mouad.invalidate(); // Rafraîchir la carte

                    } catch (JSONException e_mouad) {
                        e_mouad.printStackTrace();
                        Toast.makeText(getApplicationContext(), "Erreur de formatage JSON", Toast.LENGTH_SHORT).show();
                    }
                },
                error_mouad -> Toast.makeText(getApplicationContext(), "Erreur serveur: " + error_mouad.getMessage(), Toast.LENGTH_SHORT).show()
        );

        requestQueue_mouad.add(jsonObjectRequest_mouad);
    }

    @Override
    public void onResume() {
        super.onResume();
        mapView_mouad.onResume();
    }

    @Override
    public void onPause() {
        super.onPause();
        mapView_mouad.onPause();
    }
}

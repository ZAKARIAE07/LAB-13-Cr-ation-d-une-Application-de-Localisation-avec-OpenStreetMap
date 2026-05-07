package com.example.lab13mob;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

public class GoogleMapActivity extends AppCompatActivity {

    // Déclaration des variables d'instance
    private MapView map;  // Vue de carte OSMDroid
    private RequestQueue requestQueue;  // File d'attente pour les requêtes HTTP

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Configuration d'OSMDroid - nécessaire avant d'utiliser la bibliothèque
        Configuration.getInstance().load(getApplicationContext(), getSharedPreferences("prefs", MODE_PRIVATE));

        // Définition du layout de l'activité
        setContentView(R.layout.activity_google_map);

        // Récupération et configuration de la vue de carte
        map = findViewById(R.id.map);
        map.setTileSource(TileSourceFactory.MAPNIK);  // Source de tuiles standard OpenStreetMap
        map.setMultiTouchControls(true);   // Activer le pinch-to-zoom et autres gestes multi-touch

        // Définition de la position initiale de la carte
        map.getController().setZoom(15.0);
        map.getController().setCenter(new GeoPoint(33.5731, -7.5898)); // Exemple: Casablanca

        // Initialisation de Volley pour les requêtes HTTP
        requestQueue = Volley.newRequestQueue(getApplicationContext());

        // Chargement des marqueurs depuis l'API
        loadPositions();
    }

    /**
     * Charge les positions depuis le serveur et les affiche sur la carte
     */
    private void loadPositions() {
        String showUrl = "http://10.0.2.2/map_project/getPosition.php";  // URL du script PHP
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.POST,
                showUrl,
                null,
                response -> {
                    try {
                        if (response.getBoolean("success")) {
                            JSONArray positions = response.getJSONArray("positions");
                            
                            for (int i = 0; i < positions.length(); i++) {
                                JSONObject position = positions.getJSONObject(i);
                                double lat = position.getDouble("latitude");
                                double lng = position.getDouble("longitude");

                                Marker marker = new Marker(map);
                                marker.setPosition(new GeoPoint(lat, lng));
                                marker.setTitle("Marker " + (i + 1));

                                marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
                                map.getOverlays().add(marker);
                            }
                            map.invalidate();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                Throwable::printStackTrace
        );
        requestQueue.add(jsonObjectRequest);
    }

    @Override
    public void onResume() {
        super.onResume();
        map.onResume();
    }

    @Override
    public void onPause() {
        super.onPause();
        map.onPause();
    }
}
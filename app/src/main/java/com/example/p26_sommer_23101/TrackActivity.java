package com.example.p26_sommer_23101;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import org.osmdroid.config.Configuration;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.Polyline;
import java.util.ArrayList;

public class TrackActivity extends AppCompatActivity {

    private MapView mapView;
    private Button btnInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Configuration.getInstance().setUserAgentValue(getPackageName());

        setContentView(R.layout.activity_track);

        btnInfo = findViewById(R.id.btn_info);

        btnInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(TrackActivity.this, PackageActivity.class);
                startActivity(intent);
            }
        });
        mapView = findViewById(R.id.mapView);
        mapView.setMultiTouchControls(true);

        GeoPoint startPoint = new GeoPoint(55.043965,  82.917166);
        GeoPoint midPoint3 = new GeoPoint(55.04362, 82.95108);
        GeoPoint midPoint1 = new GeoPoint(55.04225, 82.917509);
        GeoPoint midPoint2 = new GeoPoint(55.044696, 82.945833);
        GeoPoint endPoint = new GeoPoint(55.054788, 82.972838);


        mapView.getController().setZoom(15.0);
        mapView.getController().setCenter(midPoint3);

        Marker startMarker = new Marker(mapView);
        startMarker.setPosition(startPoint);
        startMarker.setTitle("Начало доставки");
        mapView.getOverlays().add(startMarker);

        Marker endMarker = new Marker(mapView);
        endMarker.setPosition(endPoint);
        endMarker.setTitle("Пункт назначения");
        mapView.getOverlays().add(endMarker);

        Polyline line = new Polyline();
        line.setColor(Color.parseColor("#4285F4"));
        line.setWidth(8.0f);

        ArrayList<GeoPoint> routePoints = new ArrayList<>();
        routePoints.add(startPoint);
        routePoints.add(midPoint1);
        routePoints.add(midPoint2);
        routePoints.add(midPoint3);
        routePoints.add(endPoint);
        line.setPoints(routePoints);

        mapView.getOverlays().add(line);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mapView != null) mapView.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mapView != null) mapView.onPause();
    }
}
package com.example.myapplication

import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class MapLauncherActivity : AppCompatActivity(), OnMapReadyCallback {

    private var mMap: GoogleMap? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_map_launcher)

        title = "Embedded Map" // Set a title for the activity
        supportActionBar?.setDisplayHomeAsUpEnabled(true) // Enable the back button

        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map_fragment_container) as SupportMapFragment?
        mapFragment?.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        // Add a marker in Seattle and move the camera
        val seattle = LatLng(47.6062, -122.3321)
        mMap?.addMarker(MarkerOptions().position(seattle).title("Marker in Seattle"))
        mMap?.moveCamera(CameraUpdateFactory.newLatLngZoom(seattle, 10f)) // Zoom level 10f

        // You can customize the map here
        // mMap?.uiSettings?.isZoomControlsEnabled = true
        // mMap?.mapType = GoogleMap.MAP_TYPE_SATELLITE
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            onBackPressedDispatcher.onBackPressed()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}

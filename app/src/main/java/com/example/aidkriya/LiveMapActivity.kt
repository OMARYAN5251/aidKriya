package com.example.aidkriya

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.annotation.RequiresPermission
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.app.ActivityCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.material.button.MaterialButton
import com.google.android.material.floatingactionbutton.FloatingActionButton

class LiveMapActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var googleMap: GoogleMap
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    // UI elements
    private lateinit var etSearchLocation: EditText
    private lateinit var btnBack: ImageView
    private lateinit var btnFilter: ImageView
    private lateinit var fabMyLocation: FloatingActionButton
    private lateinit var cardWalkerInfo: CardView
    private lateinit var tvCardTitle: TextView
    private lateinit var walkerDetailsContainer: LinearLayout
    private lateinit var btnMainMapAction: MaterialButton

    private val LOCATION_PERMISSION_REQUEST_CODE = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_live_map)

        // Initialize UI components
        etSearchLocation = findViewById(R.id.et_search_location)
        btnBack = findViewById(R.id.btn_back)
        btnFilter = findViewById(R.id.btn_filter)
        fabMyLocation = findViewById(R.id.fab_my_location)
        cardWalkerInfo = findViewById(R.id.card_walker_info)
        tvCardTitle = findViewById(R.id.tv_card_title)
        walkerDetailsContainer = findViewById(R.id.walker_details_container)
        btnMainMapAction = findViewById(R.id.btn_main_map_action)

        // Get the SupportMapFragment and register for the callback
        val mapFragment = supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        // Set up click listeners for buttons
        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        btnFilter.setOnClickListener {
            // Handle filter button click, e.g., show a filter dialog
            // TODO: Implement filter functionality
        }

        fabMyLocation.setOnClickListener @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, android.Manifest.permission.ACCESS_COARSE_LOCATION]) {
            zoomToMyLocation()
        }

        btnMainMapAction.setOnClickListener {
            // Handle the main action button click, e.g., start a request
            // The action will depend on the state of the card (e.g., "Request Walk", "Cancel Request", "View Profile")
            // TODO: Implement action based on card state
        }
    }

    @RequiresPermission(anyOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        googleMap.uiSettings.isMapToolbarEnabled = false

        // Check for location permissions
        if (checkLocationPermission()) {
            googleMap.isMyLocationEnabled = true
            zoomToMyLocation()
        } else {
            requestLocationPermission()
        }

        // Example: Add a static marker
        val sydney = LatLng(-34.0, 151.0)
        googleMap.addMarker(MarkerOptions().position(sydney).title("Marker in Sydney"))
        googleMap.moveCamera(CameraUpdateFactory.newLatLng(sydney))

        // Set up a listener for map clicks (optional)
        googleMap.setOnMapClickListener {
            // Logic to hide the walker info card or reset its state
            tvCardTitle.text = "Select a Companion"
            walkerDetailsContainer.visibility = View.GONE
            btnMainMapAction.text = "Tap to Request Walk"
        }
    }

    private fun checkLocationPermission(): Boolean {
        return ActivityCompat.checkSelfPermission(
            this,
            android.Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun requestLocationPermission() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(android.Manifest.permission.ACCESS_FINE_LOCATION),
            LOCATION_PERMISSION_REQUEST_CODE
        )
    }

    @RequiresPermission(anyOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permission granted, re-enable my location
                if (checkLocationPermission()) {
                    googleMap.isMyLocationEnabled = true
                    zoomToMyLocation()
                }
            } else {
                // Permission denied. Handle this case, e.g., show a message to the user.
                // The My Location button won't work without this permission.
            }
        }
    }

    @RequiresPermission(anyOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    private fun zoomToMyLocation() {
        if (checkLocationPermission()) {
            fusedLocationClient.lastLocation
                .addOnSuccessListener { location: Location? ->
                    location?.let {
                        val currentLatLng = LatLng(it.latitude, it.longitude)
                        val cameraUpdate = CameraUpdateFactory.newLatLngZoom(currentLatLng, 15f)
                        googleMap.animateCamera(cameraUpdate)
                    }
                }
        }
    }

    // TODO: Add methods for fetching and displaying walkers on the map
    // TODO: Add methods for handling user selection of a walker
    // TODO: Update the walker info card dynamically based on the selected walker
}
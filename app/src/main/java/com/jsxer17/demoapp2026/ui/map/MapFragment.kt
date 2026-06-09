package com.jsxer17.demoapp2026.ui.map

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptor
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.android.gms.maps.model.MarkerOptions
import com.jsxer17.demoapp2026.R
import com.jsxer17.demoapp2026.data.remote.dto.VehicleDto
import com.jsxer17.demoapp2026.data.repository.VehicleRepository
import com.jsxer17.demoapp2026.databinding.FragmentMapBinding
import com.jsxer17.demoapp2026.utils.Resource
import com.jsxer17.demoapp2026.utils.SessionManager
import kotlinx.coroutines.launch

class MapFragment : Fragment(), OnMapReadyCallback {

    private var _binding: FragmentMapBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: MapViewModel
    private var googleMap: GoogleMap? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMapBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupViewModel()
        setupToolbar()
        
        val mapFragment = childFragmentManager.findFragmentById(R.id.mapView) as? SupportMapFragment
            ?: SupportMapFragment.newInstance().also {
                childFragmentManager.beginTransaction().replace(R.id.mapView, it).commit()
            }
        mapFragment.getMapAsync(this)
    }

    private fun setupViewModel() {
        val repository = VehicleRepository()
        val factory = MapViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[MapViewModel::class.java]
    }

    private fun setupToolbar() {
        binding.toolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_logout -> {
                    logout()
                    true
                }
                else -> false
            }
        }
    }

    private fun logout() {
        val sessionManager = SessionManager(requireContext())
        lifecycleScope.launch {
            sessionManager.clearSession()
            findNavController().navigate(R.id.action_global_loginFragment)
        }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        observeViewModel()
        viewModel.getVehicles()
    }

    private fun observeViewModel() {
        viewModel.vehiclesState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    // Show loading if needed
                }
                is Resource.Success -> {
                    displayVehicles(resource.data.data)
                }
                is Resource.Error -> {
                    Toast.makeText(requireContext(), resource.message, Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun displayVehicles(vehicles: List<VehicleDto>) {
        googleMap?.clear()
        if (vehicles.isEmpty()) return

        val builder = LatLngBounds.Builder()
        for (vehicle in vehicles) {
            val position = LatLng(vehicle.latitude, vehicle.longitude)
            builder.include(position)

            val markerIcon = createCustomMarkerBitmap(requireContext(), vehicle)

            googleMap?.addMarker(
                MarkerOptions()
                    .position(position)
                    .anchor(0.5f, 0.5f)
                    .icon(markerIcon)
                    .flat(true)
            )
        }

        try {
            val bounds = builder.build()
            googleMap?.animateCamera(CameraUpdateFactory.newLatLngBounds(bounds, 150))
        } catch (e: Exception) {
            // Handle case with few vehicles
        }
    }

    private fun createCustomMarkerBitmap(context: Context, vehicle: VehicleDto): BitmapDescriptor? {
        val markerView = LayoutInflater.from(context).inflate(R.layout.marker_vehicle, null)
        
        val ivVehicle = markerView.findViewById<ImageView>(R.id.ivVehicle)
        val tvPlate = markerView.findViewById<TextView>(R.id.tvPlate)
        val tvSpeed = markerView.findViewById<TextView>(R.id.tvSpeed)
        val llInfoContainer = markerView.findViewById<LinearLayout>(R.id.llInfoContainer)

        tvPlate.text = vehicle.plate
        tvSpeed.text = vehicle.speed
        
        // Choose icon and styles based on status
        if (vehicle.status == "green") {
            ivVehicle.setImageResource(R.drawable.green)
            llInfoContainer.setBackgroundResource(R.drawable.bg_plate_green)
            tvPlate.setTextColor(ContextCompat.getColor(context, android.R.color.holo_green_dark))
        } else {
            ivVehicle.setImageResource(R.drawable.red)
            llInfoContainer.setBackgroundResource(R.drawable.bg_plate_red)
            tvPlate.setTextColor(ContextCompat.getColor(context, android.R.color.holo_red_dark))
        }
        
        // Rotate only the car icon according to the angle
        ivVehicle.rotation = vehicle.angle

        markerView.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED)
        markerView.layout(0, 0, markerView.measuredWidth, markerView.measuredHeight)
        
        val bitmap = Bitmap.createBitmap(markerView.measuredWidth, markerView.measuredHeight, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        markerView.draw(canvas)

        return BitmapDescriptorFactory.fromBitmap(bitmap)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

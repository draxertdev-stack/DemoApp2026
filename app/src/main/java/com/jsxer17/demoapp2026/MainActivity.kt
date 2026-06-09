package com.jsxer17.demoapp2026

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.findNavController
import com.jsxer17.demoapp2026.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navController = findNavController(R.id.nav_host_fragment)

        // Escuchar cambios de destino para mostrar/ocultar la barra personalizada
        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.splashFragment, R.id.loginFragment, R.id.forgotPasswordFragment -> {
                    binding.customBottomBar.visibility = View.GONE
                }
                else -> {
                    binding.customBottomBar.visibility = View.VISIBLE
                    updateBottomBarSelection(destination.id)
                }
            }
        }

        setupCustomBottomBar(navController)
    }

    private fun setupCustomBottomBar(navController: NavController) {
        binding.itemDelivery.setOnClickListener {
            if (navController.currentDestination?.id != R.id.mapFragment) {
                navController.navigate(R.id.mapFragment)
            }
        }

        binding.itemInvoice.setOnClickListener {
            if (navController.currentDestination?.id != R.id.billingFragment) {
                navController.navigate(R.id.billingFragment)
            }
        }

        binding.itemPerson.setOnClickListener {
            if (navController.currentDestination?.id != R.id.profileFragment) {
                navController.navigate(R.id.profileFragment)
            }
        }

        binding.itemNotifications.setOnClickListener {
            if (navController.currentDestination?.id != R.id.notificationFragment) {
                navController.navigate(R.id.notificationFragment)
            }
        }
    }

    private fun updateBottomBarSelection(destinationId: Int) {
        // Reset backgrounds
        binding.itemDelivery.background = null
        binding.itemInvoice.background = null
        binding.itemPerson.background = null
        binding.itemNotifications.background = null

        // Set selected background based on destination
        when (destinationId) {
            R.id.mapFragment -> {
                binding.itemDelivery.setBackgroundResource(R.drawable.bg_selected_item)
            }
            R.id.billingFragment -> {
                binding.itemInvoice.setBackgroundResource(R.drawable.bg_selected_item)
            }
            R.id.profileFragment -> {
                binding.itemPerson.setBackgroundResource(R.drawable.bg_selected_item)
            }
            R.id.notificationFragment -> {
                binding.itemNotifications.setBackgroundResource(R.drawable.bg_selected_item)
            }
        }
    }
}

package com.jsxer17.demoapp2026.ui.notification

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.jsxer17.demoapp2026.R
import com.jsxer17.demoapp2026.data.repository.NotificationRepository
import com.jsxer17.demoapp2026.databinding.FragmentNotificationBinding
import com.jsxer17.demoapp2026.utils.Resource
import com.jsxer17.demoapp2026.utils.SessionManager
import kotlinx.coroutines.launch

class NotificationFragment : Fragment() {

    private var _binding: FragmentNotificationBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: NotificationViewModel
    private lateinit var adapter: NotificationAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNotificationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupViewModel()
        setupRecyclerView()
        setupToolbar()
        observeViewModel()

        viewModel.getNotifications()
    }

    private fun setupViewModel() {
        val repository = NotificationRepository()
        val factory = NotificationViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[NotificationViewModel::class.java]
    }

    private fun setupRecyclerView() {
        adapter = NotificationAdapter { notification ->
            Toast.makeText(requireContext(), "Eliminar: ${notification.invoice_number}", Toast.LENGTH_SHORT).show()
        }
        binding.rvNotifications.layoutManager = LinearLayoutManager(requireContext())
        binding.rvNotifications.adapter = adapter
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

    private fun observeViewModel() {
        viewModel.notificationsState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    // Puedes añadir un ProgressBar en fragment_notification.xml si lo deseas
                }
                is Resource.Success -> {
                    adapter.updateData(resource.data.data)
                }
                is Resource.Error -> {
                    Toast.makeText(requireContext(), resource.message, Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

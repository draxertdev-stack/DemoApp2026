package com.jsxer17.demoapp2026.ui.login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.jsxer17.demoapp2026.R
import com.jsxer17.demoapp2026.data.repository.AuthRepository
import com.jsxer17.demoapp2026.databinding.FragmentLoginBinding
import com.jsxer17.demoapp2026.utils.Resource
import com.jsxer17.demoapp2026.utils.SessionManager
import kotlinx.coroutines.launch

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: LoginViewModel
    private lateinit var sessionManager: SessionManager

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        sessionManager = SessionManager(requireContext())
        setupViewModel()
        setupListeners()
        observeLogin()
    }

    private fun setupViewModel() {
        val repository = AuthRepository()
        val factory = LoginViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[LoginViewModel::class.java]
    }

    private fun setupListeners() {
        binding.btnLogin.setOnClickListener {
            val user = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (user.isEmpty()) {
                binding.etEmail.error = "Ingrese usuario"
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                binding.etPassword.error = "Ingrese contraseña"
                return@setOnClickListener
            }

            viewModel.login(user, password)
        }

        binding.btnForgotPassword.setOnClickListener {
            findNavController().navigate(R.id.forgotPasswordFragment)
        }
    }

    private fun observeLogin() {
        viewModel.loginState.observe(viewLifecycleOwner) { result ->
            when (result) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    
                    val token = result.data.data?.token_value
                    if (binding.cbRememberMe.isChecked && token != null) {
                        lifecycleScope.launch {
                            sessionManager.saveToken(token)
                        }
                    }

                    Toast.makeText(
                        requireContext(),
                        result.data.message,
                        Toast.LENGTH_LONG
                    ).show()

                    findNavController().navigate(R.id.action_loginFragment_to_mapFragment)
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(requireContext(), result.message, Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

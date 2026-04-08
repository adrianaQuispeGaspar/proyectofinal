package com.example.autodrivemanager

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.autodrivemanager.databinding.FragmentLoginBinding
import com.example.autodrivemanager.utils.SessionManager
import com.example.autodrivemanager.viewmodel.LoginViewModel

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"


/**
 * A simple [Fragment] subclass.
 * Use the [LoginFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class LoginFragment : Fragment() {
    private lateinit var binding: FragmentLoginBinding
    private lateinit var viewModel: LoginViewModel
    private lateinit var sessionManager: SessionManager

    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = LoginViewModel(requireContext())
        sessionManager = SessionManager(requireContext())
        val shared = requireContext().getSharedPreferences("user_data", Context.MODE_PRIVATE)

        binding.btnLogin.setOnClickListener {

            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()

            val savedEmail = shared.getString("email", "")
            val savedPassword = shared.getString("password", "")

            if (email == savedEmail && password == savedPassword) {

                Toast.makeText(requireContext(), "Login correcto", Toast.LENGTH_SHORT).show()
                findNavController().navigate(R.id.carListFragment)

            } else {
                Toast.makeText(requireContext(), "Credenciales incorrectas", Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.loginResult.observe(viewLifecycleOwner) { result ->

            result.onSuccess { token ->

                sessionManager.saveToken(token)
                val savedToken = sessionManager.getToken()
                Log.d("TOKEN_GUARDADO", "Token guardado: $savedToken")

                Toast.makeText(requireContext(), "Login exitoso", Toast.LENGTH_SHORT).show()
                Log.d("TOKEN_DEBUG", "Token: $token")

                // AQUI VA EL LOGIN
                binding.btnLogin.setOnClickListener {
                    findNavController().navigate(R.id.action_loginFragment_to_carListFragment)
                    Log.d("TEST_BTN", "Botón presionado 🔥")
                }
                //esto solo es temporal
                /*binding.btnLogin.setOnClickListener {

                    val email = binding.etEmail.text.toString()
                    val password = binding.etPassword.text.toString()

                    if (email.isEmpty() || password.isEmpty()) {
                        Toast.makeText(requireContext(), "Completa los campos", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    }

                    Toast.makeText(requireContext(), "Login exitoso (modo prueba)", Toast.LENGTH_SHORT).show()

                    findNavController().navigate(R.id.carListFragment)
                }*/
            }

            result.onFailure {
                Toast.makeText(requireContext(), it.message, Toast.LENGTH_LONG).show()
            }
        }
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment LoginFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic fun newInstance(param1: String, param2: String) =
                LoginFragment().apply {
                    arguments = Bundle().apply {
                        putString(ARG_PARAM1, param1)
                        putString(ARG_PARAM2, param2)
                    }
                }
    }
}
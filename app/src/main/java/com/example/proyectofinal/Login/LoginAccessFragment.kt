package com.example.proyectofinal.Login

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.proyectofinal.Principal.PrincipalActivity
import com.example.proyectofinal.R
import com.example.proyectofinal.R.id.action_loginAccessFragment_to_loginQrAccessFragment
import com.example.proyectofinal.databinding.FragmentLoginAccessBinding
import kotlin.toString

class LoginAccessFragment : Fragment() {

    var _binding: FragmentLoginAccessBinding? = null
    val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentLoginAccessBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.Btn1.setOnClickListener {

            val dni = binding.dniEditTxt.text.toString()

            if (dni.isEmpty()) {
                Toast.makeText(requireContext(), "Ingrese su DNI", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val action = LoginAccessFragmentDirections
                .actionLoginAccessFragmentToLoginSecundaryFragment(dni)

            findNavController().navigate(action)


        }

        binding.Btn2.setOnClickListener {

           findNavController().navigate(action_loginAccessFragment_to_loginQrAccessFragment)
        }

    }





}
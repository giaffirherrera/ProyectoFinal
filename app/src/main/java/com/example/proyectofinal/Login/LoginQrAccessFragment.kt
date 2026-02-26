package com.example.proyectofinal.Login

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.proyectofinal.Principal.PrincipalActivity
import com.example.proyectofinal.R
import com.example.proyectofinal.databinding.FragmentLoginAccessBinding
import com.example.proyectofinal.databinding.FragmentLoginQrAccessBinding


class LoginQrAccessFragment : Fragment() {


    var _binding: FragmentLoginQrAccessBinding? = null
    val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentLoginQrAccessBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.Btn3.setOnClickListener {

            val intent = Intent(requireActivity(), PrincipalActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }

    }
}
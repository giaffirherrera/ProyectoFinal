package com.example.proyectofinal.Login

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.proyectofinal.R
import com.example.proyectofinal.databinding.FragmentLoginAccessBinding
import com.example.proyectofinal.databinding.FragmentLoginQrAccessBinding

class LoginSecundaryFragment : Fragment() {

    var _binding: FragmentLoginQrAccessBinding? = null
    val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_login_secundary, container, false)
    }
}
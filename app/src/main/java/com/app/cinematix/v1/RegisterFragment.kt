package com.app.cinematix.v1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.app.cinematix.v1.utils.SessionManager

class RegisterFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_register, container, false)
        val session = SessionManager(requireContext())
        
        val btnRegister = view.findViewById<Button>(R.id.btnRegister)
        val etName = view.findViewById<EditText>(R.id.etName)
        
        btnRegister.setOnClickListener {
            val name = etName.text.toString()
            if (name.isNotEmpty()) {
                session.isLoggedIn = true
                session.userName = name
                Toast.makeText(requireContext(), "Registration Successful", Toast.LENGTH_SHORT).show()
                requireActivity().finish()
            } else {
                Toast.makeText(requireContext(), "Please enter name", Toast.LENGTH_SHORT).show()
            }
        }
        return view
    }
}

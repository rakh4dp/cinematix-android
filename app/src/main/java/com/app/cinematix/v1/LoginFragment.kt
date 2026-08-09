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

class LoginFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_login, container, false)
        val session = SessionManager(requireContext())
        
        val btnLogin = view.findViewById<Button>(R.id.btnLogin)
        val etEmail = view.findViewById<EditText>(R.id.etEmail)
        
        btnLogin.setOnClickListener {
            val email = etEmail.text.toString()
            if (email.isNotEmpty()) {
                session.isLoggedIn = true
                session.userName = email.substringBefore("@")
                Toast.makeText(requireContext(), "Login Successful", Toast.LENGTH_SHORT).show()
                requireActivity().finish()
            } else {
                Toast.makeText(requireContext(), "Please enter email", Toast.LENGTH_SHORT).show()
            }
        }
        return view
    }
}

package com.app.cinematix.v1

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.app.cinematix.v1.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onResume() {
        super.onResume()
        updateProfileUI()
    }

    private fun updateProfileUI() {
        val session = com.app.cinematix.v1.utils.SessionManager(requireContext())
        
        if (session.isLoggedIn) {
            binding.layoutAuthenticated.visibility = View.VISIBLE
            binding.layoutUnauthenticated.visibility = View.GONE
            
            binding.tvUserName.text = session.userName
            binding.tvUserEmail.text = "${session.userName?.lowercase()?.replace(" ", "")}@email.com"
            
            binding.tvLogout.setOnClickListener {
                session.logout()
                updateProfileUI()
            }
        } else {
            binding.layoutAuthenticated.visibility = View.GONE
            binding.layoutUnauthenticated.visibility = View.VISIBLE
            
            binding.btnLoginRegister.setOnClickListener {
                val intent = Intent(requireContext(), AuthActivity::class.java)
                startActivity(intent)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

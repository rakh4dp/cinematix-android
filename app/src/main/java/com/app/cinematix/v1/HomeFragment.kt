package com.app.cinematix.v1

import android.content.Intent
import android.content.pm.PackageManager
import android.location.Geocoder
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.cinematix.v1.databinding.FragmentHomeBinding
import com.app.cinematix.v1.utils.DummyData
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import java.util.Locale

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupNowPlaying()
        setupComingSoon()
        setupCategoryAndSeeAll()
        
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())
        requestLocationPermission()
    }

    private fun requestLocationPermission() {
        if (ContextCompat.checkSelfPermission(requireContext(), android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(arrayOf(android.Manifest.permission.ACCESS_FINE_LOCATION), 100)
        } else {
            fetchLocation()
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 100 && grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            fetchLocation()
        }
    }

    private fun fetchLocation() {
        if (ActivityCompat.checkSelfPermission(requireContext(), android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return
        }
        val priority = com.google.android.gms.location.Priority.PRIORITY_HIGH_ACCURACY
        fusedLocationClient.getCurrentLocation(priority, null).addOnSuccessListener { location ->
            if (location != null && _binding != null) {
                try {
                    val geocoder = Geocoder(requireContext(), Locale.getDefault())
                    val addresses = geocoder.getFromLocation(location.latitude, location.longitude, 1)
                    if (!addresses.isNullOrEmpty()) {
                        var city = ""
                        val locality = addresses[0].locality
                        val subAdmin = addresses[0].subAdminArea
                        
                        if (subAdmin != null && (subAdmin.contains("Kota", ignoreCase = true) || subAdmin.contains("Kabupaten", ignoreCase = true))) {
                            city = subAdmin.replace("Kota ", "", ignoreCase = true).replace("Kabupaten ", "", ignoreCase = true)
                        } else if (locality != null && !locality.contains("Kecamatan", ignoreCase = true)) {
                            city = locality
                        } else if (addresses[0].adminArea != null) {
                            city = addresses[0].adminArea
                        }

                        if (city.isNotEmpty()) {
                            binding.tvCity.text = city
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }

    private fun setupNowPlaying() {
        val movies = DummyData.nowPlayingMovies
        binding.rvNowPlaying.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = NowPlayingAdapter(movies)
        }
    }

    private fun setupComingSoon() {
        val movies = DummyData.comingSoonMovies
        binding.rvComingSoon.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = ComingSoonAdapter(movies)
        }
    }

    private fun setupCategoryAndSeeAll() {
        binding.layoutMenuPromo.setOnClickListener {
            val intent = Intent(requireContext(), PlaceholderActivity::class.java).apply { putExtra("title", "PROMO") }
            startActivity(intent)
        }
        binding.layoutMenuFood.setOnClickListener {
            val intent = Intent(requireContext(), PlaceholderActivity::class.java).apply { putExtra("title", "FOOD & DRINK") }
            startActivity(intent)
        }
        binding.layoutMenuGenre.setOnClickListener {
            val intent = Intent(requireContext(), PlaceholderActivity::class.java).apply { putExtra("title", "GENRE") }
            startActivity(intent)
        }
        binding.layoutMenuNews.setOnClickListener {
            val intent = Intent(requireContext(), PlaceholderActivity::class.java).apply { putExtra("title", "NEWS") }
            startActivity(intent)
        }
        binding.ivSearch.setOnClickListener {
            val intent = Intent(requireContext(), PlaceholderActivity::class.java).apply { putExtra("title", "SEARCH") }
            startActivity(intent)
        }
        binding.ivNotif.setOnClickListener {
            val intent = Intent(requireContext(), PlaceholderActivity::class.java).apply { putExtra("title", "NOTIFICATIONS") }
            startActivity(intent)
        }
        
        binding.tvSeeAllNowPlaying.setOnClickListener {
            if (requireActivity() is MainActivity) {
                (requireActivity() as MainActivity).navigateToMovies("NOW_PLAYING")
            }
        }
        binding.tvSeeAllComingSoon.setOnClickListener {
            if (requireActivity() is MainActivity) {
                (requireActivity() as MainActivity).navigateToMovies("COMING_SOON")
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

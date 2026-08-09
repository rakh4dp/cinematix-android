package com.app.cinematix.v1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.cinematix.v1.databinding.FragmentCinemasBinding

class CinemasFragment : Fragment() {

    private var _binding: FragmentCinemasBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCinemasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupCinemas()
    }

    private fun setupCinemas() {
        val cinemas = listOf(
            Cinema(
                name = "CGV Grand Indonesia",
                address = "Grand Indonesia Shopping Town, Jakarta Pusat",
                mapsUrl = "https://maps.google.com/?q=CGV+Grand+Indonesia"
            ),
            Cinema(
                name = "CGV Cinemas Blitz Megaplex",
                address = "Paris Van Java Mall, Bandung",
                mapsUrl = "https://maps.google.com/?q=CGV+Paris+Van+Java"
            ),
            Cinema(
                name = "XXI Plaza Senayan",
                address = "Plaza Senayan, Jl. Asia Afrika, Jakarta Pusat",
                mapsUrl = "https://maps.google.com/?q=XXI+Plaza+Senayan"
            ),
            Cinema(
                name = "XXI Summarecon Mal Serpong",
                address = "Summarecon Mal Serpong, Tangerang",
                mapsUrl = "https://maps.google.com/?q=XXI+Summarecon+Serpong"
            ),
            Cinema(
                name = "Cinepolis Lippo Mall Puri",
                address = "Lippo Mall Puri, Jakarta Barat",
                mapsUrl = "https://maps.google.com/?q=Cinepolis+Lippo+Mall+Puri"
            ),
            Cinema(
                name = "Cinepolis Mall of Indonesia",
                address = "Mall of Indonesia, Kelapa Gading, Jakarta Utara",
                mapsUrl = "https://maps.google.com/?q=Cinepolis+Mall+of+Indonesia"
            ),
            Cinema(
                name = "IMAX Gandaria City",
                address = "Gandaria City Mall, Jakarta Selatan",
                mapsUrl = "https://maps.google.com/?q=IMAX+Gandaria+City"
            ),
            Cinema(
                name = "Platinum Cineplex Bekasi",
                address = "Bekasi Square, Kota Bekasi",
                mapsUrl = "https://maps.google.com/?q=Platinum+Cineplex+Bekasi"
            )
        )

        binding.rvCinemas.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = CinemasAdapter(cinemas)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

package com.app.cinematix.v1

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.app.cinematix.v1.utils.DummyData

class MovieScheduleFragment : Fragment() {

    private lateinit var adapter: ScheduleAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_movie_schedule, container, false)
        val rvScheduleCinemas = view.findViewById<RecyclerView>(R.id.rvScheduleCinemas)

        val movieTitle = arguments?.getString("title") ?: "Movie Title"

        adapter = ScheduleAdapter(DummyData.cinemas) { time, cinema ->
            val intent = Intent(requireContext(), SeatSelectionActivity::class.java)
            intent.putExtra("title", movieTitle)
            intent.putExtra("time", time)
            intent.putExtra("cinema", cinema)
            startActivity(intent)
        }
        
        val cvDateToday = view.findViewById<androidx.cardview.widget.CardView>(R.id.cvDateToday)
        val cvDateThu = view.findViewById<androidx.cardview.widget.CardView>(R.id.cvDateThu)
        val cvDateFri = view.findViewById<androidx.cardview.widget.CardView>(R.id.cvDateFri)

        val tvDateTodayLabel = view.findViewById<android.widget.TextView>(R.id.tvDateTodayLabel)
        val tvDateTodayNumber = view.findViewById<android.widget.TextView>(R.id.tvDateTodayNumber)
        val tvDateThuLabel = view.findViewById<android.widget.TextView>(R.id.tvDateThuLabel)
        val tvDateThuNumber = view.findViewById<android.widget.TextView>(R.id.tvDateThuNumber)
        val tvDateFriLabel = view.findViewById<android.widget.TextView>(R.id.tvDateFriLabel)
        val tvDateFriNumber = view.findViewById<android.widget.TextView>(R.id.tvDateFriNumber)
        
        // Setup Real-time Dates
        val calendar = java.util.Calendar.getInstance()
        val formatLabel = java.text.SimpleDateFormat("EEE", java.util.Locale.US)
        val formatNum = java.text.SimpleDateFormat("dd", java.util.Locale.US)
        
        tvDateTodayLabel.text = "Today"
        tvDateTodayNumber.text = formatNum.format(calendar.time)
        
        calendar.add(java.util.Calendar.DAY_OF_YEAR, 1)
        tvDateThuLabel.text = formatLabel.format(calendar.time)
        tvDateThuNumber.text = formatNum.format(calendar.time)
        
        calendar.add(java.util.Calendar.DAY_OF_YEAR, 1)
        tvDateFriLabel.text = formatLabel.format(calendar.time)
        tvDateFriNumber.text = formatNum.format(calendar.time)

        val selectedColor = androidx.core.content.ContextCompat.getColor(requireContext(), R.color.yellow_accent)
        val unselectedColor = androidx.core.content.ContextCompat.getColor(requireContext(), R.color.bg_card)
        val selectedTextColor = androidx.core.content.ContextCompat.getColor(requireContext(), R.color.black)
        val unselectedTextColor = androidx.core.content.ContextCompat.getColor(requireContext(), R.color.white)

        fun selectDate(selectedCard: androidx.cardview.widget.CardView, isToday: Boolean) {
            // Reset all
            cvDateToday.setCardBackgroundColor(unselectedColor)
            cvDateThu.setCardBackgroundColor(unselectedColor)
            cvDateFri.setCardBackgroundColor(unselectedColor)
            tvDateTodayLabel.setTextColor(unselectedTextColor)
            tvDateTodayNumber.setTextColor(unselectedTextColor)
            tvDateThuLabel.setTextColor(unselectedTextColor)
            tvDateThuNumber.setTextColor(unselectedTextColor)
            tvDateFriLabel.setTextColor(unselectedTextColor)
            tvDateFriNumber.setTextColor(unselectedTextColor)

            // Select
            selectedCard.setCardBackgroundColor(selectedColor)
            when (selectedCard) {
                cvDateToday -> {
                    tvDateTodayLabel.setTextColor(selectedTextColor)
                    tvDateTodayNumber.setTextColor(selectedTextColor)
                }
                cvDateThu -> {
                    tvDateThuLabel.setTextColor(selectedTextColor)
                    tvDateThuNumber.setTextColor(selectedTextColor)
                }
                cvDateFri -> {
                    tvDateFriLabel.setTextColor(selectedTextColor)
                    tvDateFriNumber.setTextColor(selectedTextColor)
                }
            }

            adapter.setTodaySelected(isToday)
        }

        cvDateToday.setOnClickListener { selectDate(cvDateToday, true) }
        cvDateThu.setOnClickListener { selectDate(cvDateThu, false) }
        cvDateFri.setOnClickListener { selectDate(cvDateFri, false) }

        rvScheduleCinemas.layoutManager = LinearLayoutManager(requireContext())
        rvScheduleCinemas.adapter = adapter
        
        // Initial setup
        selectDate(cvDateToday, true)
        
        calculateDistances()
        
        return view
    }

    private fun calculateDistances() {
        if (androidx.core.app.ActivityCompat.checkSelfPermission(requireContext(), android.Manifest.permission.ACCESS_FINE_LOCATION) == android.content.pm.PackageManager.PERMISSION_GRANTED) {
            val fusedLocationClient = com.google.android.gms.location.LocationServices.getFusedLocationProviderClient(requireActivity())
            val priority = com.google.android.gms.location.Priority.PRIORITY_HIGH_ACCURACY
            fusedLocationClient.getCurrentLocation(priority, null).addOnSuccessListener { location ->
                if (location != null) {
                    val cinemas = DummyData.cinemas
                    for (cinema in cinemas) {
                        val results = FloatArray(1)
                        android.location.Location.distanceBetween(location.latitude, location.longitude, cinema.lat, cinema.lng, results)
                        cinema.distance = (results[0] / 1000.0)
                        cinema.distanceText = String.format(java.util.Locale.US, "%.1f km", cinema.distance)
                    }
                    val sortedCinemas = cinemas.sortedBy { it.distance }
                    adapter.updateCinemas(sortedCinemas)
                }
            }
        }
    }

    companion object {
        fun newInstance(title: String): MovieScheduleFragment {
            val fragment = MovieScheduleFragment()
            val args = Bundle()
            args.putString("title", title)
            fragment.arguments = args
            return fragment
        }
    }
}

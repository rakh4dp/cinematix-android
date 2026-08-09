package com.app.cinematix.v1

import android.os.Bundle
import android.util.TypedValue
import android.view.Gravity
import android.widget.GridLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.app.cinematix.v1.databinding.ActivitySeatSelectionBinding
import java.text.NumberFormat
import java.util.Locale

class SeatSelectionActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySeatSelectionBinding

    private val pricePerSeat = 50000
    private var selectedSeatsCount = 0

    // 8 rows, 14 columns (3 seats, aisle, 6 seats, aisle, 3 seats)
    private val rows = 8
    private val cols = 14

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySeatSelectionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("title") ?: "Movie Title"
        val time = intent.getStringExtra("time") ?: "14:30"
        val cinema = intent.getStringExtra("cinema") ?: "CGV Grand Indonesia"

        binding.tvSeatTitle.text = title
        binding.tvSeatSubtitle.text = "$cinema • $time"

        binding.ivBack.setOnClickListener {
            finish()
        }

        val session = com.app.cinematix.v1.utils.SessionManager(this)

        binding.btnConfirmSeat.setOnClickListener {
            if (selectedSeatsCount > 0) {
                if (session.isLoggedIn) {
                    val intent = android.content.Intent(this, PaymentActivity::class.java)
                    intent.putExtra("title", title)
                    intent.putExtra("cinema", cinema)
                    intent.putExtra("time", time)
                    intent.putExtra("price", selectedSeatsCount * pricePerSeat)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Please login first to continue", Toast.LENGTH_SHORT).show()
                    val intent = android.content.Intent(this, AuthActivity::class.java)
                    startActivity(intent)
                }
            } else {
                Toast.makeText(this, "Pilih kursi terlebih dahulu!", Toast.LENGTH_SHORT).show()
            }
        }

        setupSeatsGrid()
        updateTotalPrice()
    }

    private fun setupSeatsGrid() {
        binding.layoutSeats.rowCount = rows
        binding.layoutSeats.columnCount = cols

        val seatSize = dpToPx(28f).toInt()
        val seatMargin = dpToPx(3f).toInt()
        val aisleSize = dpToPx(16f).toInt()

        for (r in 0 until rows) {
            val rowLetter = (65 + r).toChar().toString() // A, B, C...
            var seatNumber = 1

            for (c in 0 until cols) {
                // Lorong (Aisle) di index 3 dan 10
                if (c == 3 || c == 10) {
                    val spacer = android.view.View(this)
                    val params = GridLayout.LayoutParams()
                    params.width = aisleSize
                    params.height = seatSize
                    spacer.layoutParams = params
                    binding.layoutSeats.addView(spacer)
                    continue
                }

                val seatView = TextView(this)
                val params = GridLayout.LayoutParams()
                params.width = seatSize
                params.height = seatSize
                params.setMargins(seatMargin, seatMargin, seatMargin, seatMargin)
                seatView.layoutParams = params
                
                seatView.gravity = Gravity.CENTER
                seatView.textSize = 8f
                seatView.setTypeface(null, android.graphics.Typeface.BOLD)
                seatView.text = "$rowLetter$seatNumber"
                seatNumber++

                // Simulasi kursi yang sudah dipesan (reserved) secara acak atau hardcoded
                val isReserved = (r == 2 && c == 5) || (r == 2 && c == 6) || (r == 5 && c == 11)

                if (isReserved) {
                    seatView.background = ContextCompat.getDrawable(this, R.drawable.bg_seat_reserved)
                    seatView.setTextColor(ContextCompat.getColor(this, R.color.text_muted))
                    seatView.tag = "reserved"
                } else {
                    seatView.background = ContextCompat.getDrawable(this, R.drawable.bg_seat_available)
                    // The available background is white, so text must be dark
                    seatView.setTextColor(ContextCompat.getColor(this, R.color.navy_main))
                    seatView.tag = "available"

                    seatView.setOnClickListener {
                        toggleSeat(seatView)
                    }
                }

                binding.layoutSeats.addView(seatView)
            }
        }
    }

    private fun toggleSeat(seatView: TextView) {
        if (seatView.tag == "available") {
            seatView.background = ContextCompat.getDrawable(this, R.drawable.bg_seat_selected)
            seatView.tag = "selected"
            selectedSeatsCount++
        } else if (seatView.tag == "selected") {
            seatView.background = ContextCompat.getDrawable(this, R.drawable.bg_seat_available)
            seatView.tag = "available"
            selectedSeatsCount--
        }
        updateTotalPrice()
    }

    private fun updateTotalPrice() {
        val total = selectedSeatsCount * pricePerSeat
        val localeID = Locale("in", "ID")
        val formatRupiah = NumberFormat.getCurrencyInstance(localeID)
        binding.tvTotalPrice.text = formatRupiah.format(total).replace("Rp", "Rp ")
    }

    private fun dpToPx(dp: Float): Float {
        return TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            dp,
            resources.displayMetrics
        )
    }
}

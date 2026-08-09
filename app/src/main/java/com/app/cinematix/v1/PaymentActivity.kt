package com.app.cinematix.v1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        val title = intent.getStringExtra("title") ?: ""
        val cinema = intent.getStringExtra("cinema") ?: ""
        val time = intent.getStringExtra("time") ?: ""
        val price = intent.getIntExtra("price", 0)

        findViewById<TextView>(R.id.tvMovieTitle).text = title
        findViewById<TextView>(R.id.tvCinema).text = cinema
        findViewById<TextView>(R.id.tvTime).text = time

        val localeID = Locale("in", "ID")
        val formatRupiah = NumberFormat.getCurrencyInstance(localeID)
        findViewById<TextView>(R.id.tvTotal).text = formatRupiah.format(price).replace("Rp", "Rp ")

        findViewById<ImageView>(R.id.ivBackPayment).setOnClickListener { finish() }

        findViewById<Button>(R.id.btnPay).setOnClickListener {
            val intent = Intent(this, TicketSuccessActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}

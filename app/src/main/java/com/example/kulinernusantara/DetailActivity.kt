package com.example.kulinernusantara

import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Button
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val ivPhoto: ImageView = findViewById(R.id.iv_detail_photo)
        val tvName: TextView = findViewById(R.id.tv_detail_name)
        val tvDescription: TextView = findViewById(R.id.tv_detail_description)
        val btnShare: Button = findViewById(R.id.action_share)


        val dataKuliner = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("key_kuliner", Kuliner::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Kuliner>("key_kuliner")
        }


        if (dataKuliner != null) {
            ivPhoto.setImageResource(dataKuliner.photo)
            tvName.text = dataKuliner.name
            tvDescription.text = dataKuliner.detail


            btnShare.setOnClickListener {
                val shareIntent = Intent(Intent.ACTION_SEND)
                shareIntent.type = "text/plain"
                shareIntent.putExtra(Intent.EXTRA_TEXT, "Cek kuliner enak ini: ${dataKuliner.name}")
                startActivity(Intent.createChooser(shareIntent, "Bagikan via"))
            }
        }
    }
    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}

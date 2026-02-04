package com.example.kulinernusantara

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var rvFoods: RecyclerView
    private val list = ArrayList<Kuliner>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.title = "Kuliner Nusantara"

        rvFoods = findViewById(R.id.rv_foods)
        rvFoods.setHasFixedSize(true)

        list.addAll(getListKuliner())
        showRecyclerList()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.about_page -> {
                startActivity(Intent(this, AboutActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun getListKuliner(): ArrayList<Kuliner> {
        val dataName = resources.getStringArray(R.array.data_name)
        val dataDescription = resources.getStringArray(R.array.data_description)
        val dataDetail = resources.getStringArray(R.array.data_detail)
        val dataPhoto = resources.obtainTypedArray(R.array.data_photo)

        val listKuliner = ArrayList<Kuliner>()
        for (i in dataName.indices) {
            val kuliner = Kuliner(
                dataName[i],
                dataDescription[i],
                dataDetail[i],
                dataPhoto.getResourceId(i, -1)
            )
            listKuliner.add(kuliner)
        }
        dataPhoto.recycle()
        return listKuliner
    }

    private fun showRecyclerList() {
        rvFoods.layoutManager = LinearLayoutManager(this)
        rvFoods.adapter = ListKulinerAdapter(list)
    }
}

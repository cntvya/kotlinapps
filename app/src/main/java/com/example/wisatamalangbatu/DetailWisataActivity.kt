package com.example.wisatamalangbatu

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import com.example.wisatamalangbatu.model.ProfileActivity
import com.example.wisatamalangbatu.model.TempatWisata
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class DetailWisataActivity : AppCompatActivity(), OnMapReadyCallback {
    lateinit var tempatWisata: TempatWisata
    private lateinit var mMap: GoogleMap

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_wisata)

        tempatWisata = intent.getParcelableExtra("DATA_WISATA")!!

        supportActionBar?.title  = tempatWisata.namaTempat
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val namaTempat: TextView = findViewById(R.id.tv_nama_tempat)
        val imageTempat: ImageView = findViewById(R.id.img_tempat)
        val deskripsiTempat: TextView = findViewById(R.id.tv_deskripsi_tempat)
        val hargaTempat: TextView = findViewById(R.id.tv_harga_tempat)
        val lokasiTempat: TextView = findViewById(R.id.tv_lokasi_tempat)


        namaTempat.text = tempatWisata.namaTempat
        imageTempat.setImageResource(tempatWisata.gambarTempat)
        deskripsiTempat.text = tempatWisata.deskripsiTempat
        hargaTempat.text = "${tempatWisata.hargaTempat}"
        lokasiTempat.text = tempatWisata.lokasiTempat

        val maps = supportFragmentManager.findFragmentById(R.id.map_wisata) as SupportMapFragment
        maps.getMapAsync(this)


    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        val koordinat = LatLng (tempatWisata.latTempat, tempatWisata.longTempat)
         mMap.addMarker(MarkerOptions().position(koordinat).title("Marker"))
//         mMap.moveCamera(CameraUpdateFactory.newLatLng(koordinat))
         mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(koordinat, 9f))




    }
}
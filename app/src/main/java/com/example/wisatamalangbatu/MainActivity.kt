package com.example.wisatamalangbatu

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.wisatamalangbatu.adapter.TempatWisataAdapter
import com.example.wisatamalangbatu.model.ProfileActivity
import com.example.wisatamalangbatu.model.TempatWisata
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import java.util.ArrayList

class MainActivity : AppCompatActivity(), TempatWisataAdapter.OnItemClickCallback {
    val tempatWisataList = generateTempatWisataList()



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvTempatWisata: RecyclerView = findViewById(R.id.rv_tempat_wisata)
        rvTempatWisata.adapter= TempatWisataAdapter(tempatWisataList,this)
        rvTempatWisata.layoutManager = LinearLayoutManager(this)



        val btnProfile: Button = findViewById(R.id.btn_Profile)
        btnProfile.setOnClickListener{
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

    }

    fun generateTempatWisataList(): ArrayList<TempatWisata>{
        val tempatWisataList = ArrayList<TempatWisata>();

        tempatWisataList.add(
            TempatWisata(
            "Infinity World",
             R.drawable.infinityworld,
            "Jika diartikan maka Dunia Tanpa Batas. Ya di dalam Infinity World anda bisa merasakan ruang tanpa batas dengan desain masa depan. Tempat ini memiliki ruang dengan luas kurang lebih 600m2.",
            30000,
            "Jl. Ir Sukarno No.112",
                -7.8984878, 112.5520963
            )
        )
        tempatWisataList.add(
            TempatWisata(
                "Budug Asu",
                R.drawable.budugasu,
                "Budug Asu merupakan bukit yang berada di lereng gunung Arjuna Malang. Untuk menuju ke lokasi bukit ini kamu bisa naik kendaraan pribadi, tapi kendaraan kamu hanya bisa sampai kebun teh wonosari lawang.",
                10000,
                "5JVC+67G Kreweh, Gunungrejo",
                -7.8069323,112.6185285
            )
        )
        tempatWisataList.add(
            TempatWisata(
                "Ranu Kumbolo",
                R.drawable.ranukumbolo,
                "Ranu Kumbolo adalah sebuah danau yang terletak di dalam Taman Nasional Bromo Tengger Semeru, Jawa Timur, Indonesia. Danau ini merupakan bagian dari rute termudah yang berasal dari Ranu Pani menuju puncak Gunung Semeru.",
                25000,
                "Taman Nasional Bromo Tengger Semeru, Jawa Timur, Indonesia",
                -8.0491782, 112.9187489
            )
        )
        tempatWisataList.add(
            TempatWisata(
                "Gunung Bromo",
                R.drawable.bromo,
                " Gunung Bromo menjadi salah satu ikon wisata alam di Jawa Timur. Tinggi gunung ini mencapai 2.329 mdpl. Saat ini, Gunung Bromo masuk dalam Taman Nasional Bromo Tengger Semeru.",
                35000,
                "Kabupaten Probolinggo,Pasuruan,Malang,dan Kabupaten Lumajang",
                -7.9424721, 112.9442574
            )
        )
        tempatWisataList.add(
            TempatWisata(
                "Bedengan Selorejo",
                R.drawable.bedengan,
                "Sebagai bumi perkemahan, bedengan menyediakan berbagai keseruan. Penyuka kegiatan alam terbuka akan sangat menyukai tempat ini. Tak jauh dari lokasi terdapat sungai dengan air jernih.",
                5000,
                " Jl. Raya Selokerto, Godehan, Selorejo",
                -7.9397306, 112.5282715
            )
        )
        return tempatWisataList
    }




    override fun onItemClicked(tempatWisata: TempatWisata) {
        val myIntent = Intent (this,DetailWisataActivity::class.java)
        myIntent.putExtra("DATA_WISATA", tempatWisata)
        startActivity(myIntent)
    }

}
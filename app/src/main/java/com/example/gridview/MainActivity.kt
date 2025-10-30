package com.example.gridview

import android.os.Bundle
import android.widget.GridView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var listDog = mutableListOf<DogModel>()
        listDog.add(DogModel(R.drawable.dog1,"", "dog 1"))
        listDog.add(DogModel(R.drawable.dog2,"", "dog 2"))
        listDog.add(DogModel(R.drawable.dog3,"", "dog 3"))
        listDog.add(DogModel(R.drawable.dog4,"", "dog 4"))
        listDog.add(DogModel(R.drawable.dog5,"", "dog 5"))
        listDog.add(DogModel(R.drawable.dog6,"", "dog 6"))
        listDog.add(DogModel(R.drawable.dog7,"", "dog 7"))

        val gvDog =findViewById<GridView>(R.id.gvDog)
        gvDog.adapter = DogGridView(this,listDog)
    }
}
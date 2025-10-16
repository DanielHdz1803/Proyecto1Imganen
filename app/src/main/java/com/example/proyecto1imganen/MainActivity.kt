package com.example.proyecto1imganen

import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.MediaController
import android.widget.VideoView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val imagen = findViewById<ImageView>(R.id.imagen)
        val video = findViewById<VideoView>(R.id.k)
        val boton = findViewById<Button>(R.id.btn)

        val uri = Uri.parse("android.resource://${packageName}/${R.raw.perrito}")
        video.setVideoURI(uri)

        val mediaController = MediaController(this)
        mediaController.setAnchorView(video)
        video.setMediaController(mediaController)

        video.setOnPreparedListener {
            video.start()
        }

        boton.setOnClickListener {
            if (imagen.visibility == View.VISIBLE) {
                imagen.visibility = View.GONE
                boton.text = "Mostrar Imagen"
            } else {
                imagen.visibility = View.VISIBLE
                boton.text = "Ocultar Imagen"
            }
        }
    }
}

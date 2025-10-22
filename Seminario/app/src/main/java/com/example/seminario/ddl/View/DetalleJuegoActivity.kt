package com.example.seminario.ddl.View

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.seminario.databinding.DetallesBinding
import com.example.seminario.ddl.Model.Juego
import com.example.seminario.ddl.ViewModel.JuegoViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

@AndroidEntryPoint
class DetalleJuegoActivity : AppCompatActivity() {

    private lateinit var binding: DetallesBinding
    private val viewModel: JuegoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DetallesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val idJuego = intent.getIntExtra("juego_id", -1)
        if (idJuego != -1) {
            viewModel.getJuego(idJuego)
        }

        viewModel.juego.onEach { juego: Juego? ->
            juego?.let {
                binding.juegoNombre.text = it.nombre
                binding.juegoRating.text = "⭐ ${it.rating}"
                binding.juegoSlug.text = it.slug
                binding.juegoDescripcion.text = it.descripcion?: "Sin descripción"
                Glide.with(this).load(it.imagen).into(binding.juegoImagen)
            }
        }.launchIn(lifecycleScope)

        binding.volver.setOnClickListener {
            finish()
        }
    }
}
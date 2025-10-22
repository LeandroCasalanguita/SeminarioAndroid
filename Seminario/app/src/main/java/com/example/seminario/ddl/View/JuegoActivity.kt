package com.example.seminario.ddl.View

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.seminario.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint
import com.example.seminario.ddl.ViewModel.JuegoViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

@AndroidEntryPoint
class JuegoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: JuegoAdapter
    private val viewModel: JuegoViewModel by viewModels()

    private val filtroLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val generos = result.data?.getStringArrayListExtra("generos") ?: emptyList()
            val orden = result.data?.getStringExtra("orden")
            val plataforma = result.data?.getStringExtra("platforms") //

            val orderParam = when (orden) {
                "Alphabetical", "Alfabético" -> "name"
                "By release date", "Por fecha de lanzamiento" -> "released"
                "By rating", "Por calificación" -> "-rating"
                else -> null
            }

            val genresParam = if (generos.isNotEmpty()) generos.joinToString(",") { it.lowercase() } else null
            val platformsParam = plataforma

            viewModel.cargarJuegos(
                genres = genresParam,
                platforms = platformsParam,
                ordering = orderParam
            )
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = JuegoAdapter(emptyList()) { juegoId ->
            val intent = Intent(this, DetalleJuegoActivity::class.java)
            intent.putExtra("juego_id", juegoId)
            startActivity(intent)
        }

        binding.recyclerJuegos.layoutManager = LinearLayoutManager(this)
        binding.recyclerJuegos.adapter = adapter

        viewModel.loading.onEach { loading ->
            binding.buttonProgress.visibility = if (loading) View.VISIBLE else View.INVISIBLE
            binding.recyclerJuegos.visibility = if (loading) View.INVISIBLE else View.VISIBLE
        }.launchIn(lifecycleScope)

        viewModel.error.onEach { hasError ->
            if (hasError) {
                Toast.makeText(this, "Error al cargar los juegos", Toast.LENGTH_SHORT).show()
            }
        }.launchIn(lifecycleScope)

        viewModel.juegos.onEach { juegos ->
            if (juegos.isNotEmpty()) {
                adapter.actualizarLista(juegos)
                binding.recyclerJuegos.visibility = View.VISIBLE
                binding.btnFiltro.visibility = View.VISIBLE
            }
        }.launchIn(lifecycleScope)

        binding.btnFiltro.setOnClickListener {
            val intent = Intent(this, FiltroActivity::class.java)
            filtroLauncher.launch(intent)
        }

        binding.recyclerJuegos.adapter = adapter

        viewModel.cargarJuegos()
    }
}

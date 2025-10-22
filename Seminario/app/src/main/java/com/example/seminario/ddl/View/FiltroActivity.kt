package com.example.seminario.ddl.View

import android.app.Activity
import android.content.Intent
import com.example.seminario.R
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.chip.ChipGroup
import com.google.android.material.chip.Chip
import com.google.android.material.button.MaterialButton
import android.widget.RadioGroup
import android.widget.RadioButton
import android.widget.Toast

class FiltroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_filtro)

        val chipGroupFiltroTipo = findViewById<ChipGroup>(R.id.chipGroupFiltroTipo)
        val radioOrden = findViewById<RadioGroup>(R.id.radioGroupOrden)
        val btnAplicar = findViewById<MaterialButton>(R.id.btnAplicarFiltros)

        btnAplicar.setOnClickListener {
            val selectedChipId = chipGroupFiltroTipo.checkedChipId
            val selectedChip = findViewById<Chip>(selectedChipId)
            val selectedTag = selectedChip.tag?.toString() ?: ""
            val generoParam: List<String>? = if (selectedTag in listOf("action", "adventure")) listOf(selectedTag) else null
            val plataformaParam: String? = if (selectedTag in listOf("4", "18")) selectedTag else null

            if (selectedChip == null) {
                Toast.makeText(this, "Selecciona una opción", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val ordenSeleccionado = findViewById<RadioButton>(
                radioOrden.checkedRadioButtonId
            )?.text?.toString()?.trim()

            val resultIntent = Intent().apply {
                putStringArrayListExtra("generos", ArrayList(generoParam ?: emptyList()))
                putExtra("platforms", plataformaParam)
                putExtra("orden", ordenSeleccionado)
            }

            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}

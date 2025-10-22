package com.example.seminario.ddl.View

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.seminario.R
import com.example.seminario.ddl.Model.Juego

class JuegoAdapter(
    private var juegos: List<Juego>,
    private val onVerMasClick: (Int) -> Unit
) : RecyclerView.Adapter<JuegoAdapter.JuegoViewHolder>() {

    inner class JuegoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nombre: TextView = itemView.findViewById(R.id.juegoNombre)
        val rating: TextView = itemView.findViewById(R.id.juegoRating)
        val imagen: ImageView = itemView.findViewById(R.id.juegoImagen)
        val btnVerMas: Button = itemView.findViewById(R.id.verMas)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JuegoViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_juego, parent, false)
        return JuegoViewHolder(v)
    }

    override fun onBindViewHolder(holder: JuegoViewHolder, position: Int) {
        val juego = juegos[position]

        holder.nombre.text = juego.nombre
        holder.rating.text = "⭐ ${juego.rating}"

        Glide.with(holder.itemView)
            .load(juego.imagen)
            .placeholder(R.drawable.ic_launcher_foreground)
            .into(holder.imagen)

        holder.btnVerMas.setOnClickListener {
            onVerMasClick(juego.id)
        }
    }

    override fun getItemCount() = juegos.size

    fun actualizarLista(nuevosJuegos: List<Juego>) {
        juegos = nuevosJuegos
        notifyDataSetChanged()
    }
}
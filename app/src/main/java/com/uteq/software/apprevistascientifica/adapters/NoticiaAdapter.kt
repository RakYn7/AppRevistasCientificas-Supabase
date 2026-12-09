package com.uteq.software.apprevistascientifica.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.uteq.software.apprevistascientifica.R
import com.uteq.software.apprevistascientifica.models.Noticia

class NoticiaAdapter(
    private val context: Context,
    private val listaNoticias: List<Noticia>
) : BaseAdapter() {

    override fun getCount(): Int = listaNoticias.size

    override fun getItem(position: Int): Any = listaNoticias[position]

    override fun getItemId(position: Int): Long = listaNoticias[position].id.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_noticia, parent, false)

        val noticia = listaNoticias[position]

        val imgNoticia = view.findViewById<ImageView>(R.id.imgNoticia)
        val txtCategoria = view.findViewById<TextView>(R.id.txtCategoriaNoticia)
        val txtTitulo = view.findViewById<TextView>(R.id.txtTituloNoticia)
        val txtFecha = view.findViewById<TextView>(R.id.txtFechaNoticia)

        txtCategoria.text = noticia.categoria.uppercase()
        txtTitulo.text = noticia.titulo
        txtFecha.text = noticia.fecha

        Glide.with(context)
            .load(noticia.imagen_url)
            .centerCrop()
            .into(imgNoticia)

        return view
    }
}
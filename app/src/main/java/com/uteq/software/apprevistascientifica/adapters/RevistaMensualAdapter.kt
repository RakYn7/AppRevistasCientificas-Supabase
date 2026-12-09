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
import com.uteq.software.apprevistascientifica.models.RevistaMensual

class RevistaMensualAdapter(
    private val context: Context,
    private val listaRevistas: List<RevistaMensual>
) : BaseAdapter() {

    override fun getCount(): Int = listaRevistas.size

    override fun getItem(position: Int): Any = listaRevistas[position]

    override fun getItemId(position: Int): Long = listaRevistas[position].id.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_revista_mensual, parent, false)

        val revista = listaRevistas[position]

        val imgPortada = view.findViewById<ImageView>(R.id.imgPortadaRevistaMensual)
        val txtTitulo = view.findViewById<TextView>(R.id.txtTituloRevistaMensual)
        val txtFecha = view.findViewById<TextView>(R.id.txtFechaRevistaMensual)

        txtTitulo.text = revista.titulo
        txtFecha.text = revista.fecha

        Glide.with(context)
            .load(revista.portada_url)
            .centerCrop()
            .into(imgPortada)

        return view
    }
}
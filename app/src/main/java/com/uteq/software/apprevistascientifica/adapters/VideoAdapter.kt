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
import com.uteq.software.apprevistascientifica.models.VideoYoutube

class VideoAdapter(
    private val context: Context,
    private val listaVideos: List<VideoYoutube>
) : BaseAdapter() {

    override fun getCount(): Int = listaVideos.size

    override fun getItem(position: Int): Any = listaVideos[position]

    override fun getItemId(position: Int): Long = listaVideos[position].id.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_video, parent, false)

        val video = listaVideos[position]

        val imgMiniatura = view.findViewById<ImageView>(R.id.imgMiniaturaVideo)
        val txtTitulo = view.findViewById<TextView>(R.id.txtTituloVideo)
        val txtFecha = view.findViewById<TextView>(R.id.txtFechaVideo)

        txtTitulo.text = video.titulo
        txtFecha.text = video.fecha

        Glide.with(context)
            .load(video.miniatura_url)
            .centerCrop()
            .into(imgMiniatura)

        return view
    }
}
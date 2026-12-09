package com.uteq.software.apprevistascientifica

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.uteq.software.apprevistascientifica.adapters.NoticiaAdapter
import com.uteq.software.apprevistascientifica.adapters.RevistaMensualAdapter
import com.uteq.software.apprevistascientifica.adapters.VideoAdapter
import com.uteq.software.apprevistascientifica.models.Noticia
import com.uteq.software.apprevistascientifica.models.RevistaMensual
import com.uteq.software.apprevistascientifica.models.VideoYoutube
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.launch

class SupabaseListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_supabase_lista)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raizSupabase)) { v, w ->
            val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(i.left, i.top, i.right, i.bottom)
            w
        }

        val tipo = intent.getStringExtra("TIPO_CONTENIDO") ?: "NOTICIAS"

        val btnVolver = findViewById<TextView>(R.id.btnVolverSupabase)
        val txtTitulo = findViewById<TextView>(R.id.txtTituloPantallaSupabase)
        val txtEstado = findViewById<TextView>(R.id.txtEstadoSupabase)
        val listView = findViewById<ListView>(R.id.listViewSupabase)

        btnVolver.setOnClickListener { finish() }

        when (tipo) {
            "NOTICIAS" -> {
                txtTitulo.text = "Noticias UTEQ"
                cargarNoticias(txtEstado, listView)
            }
            "VIDEOS" -> {
                txtTitulo.text = "Videos UTEQ"
                cargarVideos(txtEstado, listView)
            }
            "REVISTAS" -> {
                txtTitulo.text = "Revista Mensual"
                cargarRevistasMensuales(txtEstado, listView)
            }
        }
    }

    private fun cargarNoticias(txtEstado: TextView, listView: ListView) {
        txtEstado.text = "Cargando noticias..."
        lifecycleScope.launch {
            try {
                val lista = SupabaseManager.client
                    .from("noticias")
                    .select()
                    .decodeList<Noticia>()

                listView.adapter = NoticiaAdapter(this@SupabaseListActivity, lista)
                txtEstado.text = if (lista.isEmpty()) "No hay noticias registradas"
                else "${lista.size} noticias disponibles"

                listView.setOnItemClickListener { _, _, position, _ ->
                    abrirEnlace(lista[position].enlace_url)
                }
            } catch (e: Exception) {
                txtEstado.text = "Error al cargar noticias: ${e.message}"
            }
        }
    }

    private fun cargarVideos(txtEstado: TextView, listView: ListView) {
        txtEstado.text = "Cargando videos..."
        lifecycleScope.launch {
            try {
                val lista = SupabaseManager.client
                    .from("videos_youtube")
                    .select()
                    .decodeList<VideoYoutube>()

                listView.adapter = VideoAdapter(this@SupabaseListActivity, lista)
                txtEstado.text = if (lista.isEmpty()) "No hay videos registrados"
                else "${lista.size} videos disponibles"

                listView.setOnItemClickListener { _, _, position, _ ->
                    abrirEnlace(lista[position].youtube_url)
                }
            } catch (e: Exception) {
                txtEstado.text = "Error al cargar videos: ${e.message}"
            }
        }
    }

    private fun cargarRevistasMensuales(txtEstado: TextView, listView: ListView) {
        txtEstado.text = "Cargando revistas mensuales..."
        lifecycleScope.launch {
            try {
                val lista = SupabaseManager.client
                    .from("revistas_mensuales")
                    .select()
                    .decodeList<RevistaMensual>()

                listView.adapter = RevistaMensualAdapter(this@SupabaseListActivity, lista)
                txtEstado.text = if (lista.isEmpty()) "No hay revistas mensuales registradas"
                else "${lista.size} ediciones disponibles"

                listView.setOnItemClickListener { _, _, position, _ ->
                    abrirEnlace(lista[position].pdf_url)
                }
            } catch (e: Exception) {
                txtEstado.text = "Error al cargar revistas: ${e.message}"
            }
        }
    }

    private fun abrirEnlace(url: String) {
        if (url.isBlank()) {
            Toast.makeText(this, "Este elemento no tiene enlace disponible", Toast.LENGTH_SHORT).show()
            return
        }
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (e: Exception) {
            Toast.makeText(this, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show()
        }
    }
}
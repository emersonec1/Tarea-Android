package com.example.tareaandroid

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FormWeb : AppCompatActivity() {
    private lateinit var NombreWeb: EditText
    private lateinit var Url: EditText
    private var ListaDatosWeb = ArrayList<String>()
    private lateinit var Adaptador: ArrayAdapter<String>
    private lateinit var ListaWeb: ListView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_form_web)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        NombreWeb=findViewById(R.id.txt_nombreweb)
        Url = findViewById(R.id.txt_url_web)
        ListaWeb=findViewById(R.id.listweb)
        Adaptador= ArrayAdapter(this, android.R.layout.simple_list_item_1, ListaDatosWeb)
        ListaWeb.adapter = Adaptador
        // --- Click corto: abrir la página web ---
        ListaWeb.setOnItemClickListener { parent, view, position, id ->
            val item = ListaDatosWeb[position]

            // Extraer solo la URL desde el texto guardado
            val partes = item.split("url:")
            if (partes.size > 1) {
                val urlSitioWeb = partes[1].trim()
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(protocoloWeb(urlSitioWeb)))
                    startActivity(intent)
            }
        }
        // --- Click largo: eliminar registro ---
        ListaWeb.setOnItemLongClickListener { parent, view, position, id ->
            ListaDatosWeb.removeAt(position)
            Adaptador.notifyDataSetChanged()
            Toast.makeText(this, "Registro eliminado", Toast.LENGTH_LONG).show()
            true
        }
    }
    fun ProcesarWeb(view: View) {
        val nombreweb: String = NombreWeb.text.toString().trim()
        val url: String = Url.text.toString().trim()

        val existe = ListaDatosWeb.any { it.contains("nombre: $nombreweb") }

        var error = ""
        when {
            nombreweb.isBlank() -> error = "Debe ingresar nombre de la web"
            url.isBlank() -> error = "Debe ingresar URL"
        }

        if (error.isNotEmpty()) {
            Toast.makeText(this, error, Toast.LENGTH_LONG).show()
            return
        }

        if (existe) {
            Toast.makeText(this, "Nombre existente", Toast.LENGTH_LONG).show()
        } else {
            if (validarURL(url)) {
                val mensaje = "nombre: $nombreweb url: $url"
                ListaDatosWeb.add(mensaje)
                Adaptador.notifyDataSetChanged()
                Toast.makeText(this, "Guardado", Toast.LENGTH_LONG).show()
                limpiar()
            } else {
                Toast.makeText(this, "URL inválida", Toast.LENGTH_LONG).show()
            }
        }
    }

    fun validarURL(urlSitio: String): Boolean {
        return Patterns.WEB_URL.matcher(urlSitio).matches()
    }

    fun protocoloWeb(urlSitio: String): String {
        return if (urlSitio.startsWith("https://") || urlSitio.startsWith("http://")) {
            urlSitio
        } else {
            "http://$urlSitio"
        }
    }

    fun limpiar() {
        NombreWeb.text.clear()
        Url.text.clear()
    }
}
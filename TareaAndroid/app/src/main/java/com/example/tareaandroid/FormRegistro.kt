package com.example.tareaandroid

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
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

class FormRegistro : AppCompatActivity() {
    //creamos las variables KT
    private lateinit var Run: EditText
    private lateinit var Nombre: EditText
    private lateinit var Apellido: EditText
    private lateinit var Correo: EditText
    private lateinit var Telefono: EditText
    private var ListaDatos = ArrayList<String>() //Arreglo
    private lateinit var Adaptador: ArrayAdapter<String> //Forma del Arreglo
    private lateinit var Lista: ListView //Lista donde se muestran los datos almacenados en el Arreglo

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_form_registro)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //Asignamos los valores del layout a las variables del kt
        Run = findViewById(R.id.txt_form_run)
        Nombre = findViewById(R.id.txt_form_nombre)
        Apellido = findViewById(R.id.txt_form_apellido)
        Correo = findViewById(R.id.txt_form_correo)
        Telefono = findViewById(R.id.txt_form_telefono)
        Lista = findViewById(R.id.lv_registro)
        Adaptador = ArrayAdapter(this, android.R.layout.simple_list_item_1, ListaDatos)
        Lista.adapter = Adaptador

        //Codigo para cuando presionemos un item del listview muestre info
        Lista.setOnItemClickListener { parent, view, position, id ->
            val item = ListaDatos[position]
            mostrarAlerta("Información del Registro", item)
        }
        //Codigo "Mantener para eliminar un registro"
        Lista.setOnItemLongClickListener { parent, view, position, id ->
            val item = ListaDatos[position]
            ListaDatos.removeAt(position)
            Adaptador.notifyDataSetChanged()
            Toast.makeText(this, "Registro Eliminado", Toast.LENGTH_SHORT).show()
            true
        }
    }
    //Validar y guardar
    fun ProcesarForm(view: View){
        var run: String=Run.text.toString().trim()
        var nombre: String= Nombre.text.toString().trim()
        var apellido: String= Apellido.text.toString().trim()
        var correo: String= Correo.text.toString().trim()
        var telefono: String= Telefono.text.toString().trim()
        //Validar ID
        val idexist = ListaDatos.any {it.contains("run: $run")}
        var error = ""
        when{
            run.isBlank() -> error = "Debe Ingresar Run"
            nombre.isBlank() -> error = "Debe Ingresar Nombre"
            apellido.isBlank() -> error = "Debe Ingresar Apellido"
            correo.isBlank() -> error = "Debe ingresar Correo"
            telefono.isBlank() -> error = "Debe ingresar Telefono"
        }
        if (error.isNotEmpty()){
            Toast.makeText(this, error, Toast.LENGTH_LONG).show()
            return
        }
        if (idexist){
            Toast.makeText(this, "El Run ya existe", Toast.LENGTH_LONG).show()
        }else{
            val mensaje = "run: $run, nombre: $nombre, apellido: $apellido, correo: $correo, telefono: $telefono"
            ListaDatos.add(mensaje)
            Adaptador.notifyDataSetChanged()
            Toast.makeText(this, "Guardado Correctamente", Toast.LENGTH_SHORT).show()
            mostrarAlerta("Formulario de Registro", mensaje)
            limpiar()
        }
    }
    fun limpiar(){
        Run.text.clear()
        Nombre.text.clear()
        Apellido.text.clear()
        Correo.text.clear()
        Telefono.text.clear()
    }
    fun mostrarAlerta(titulo: String, mensaje : String){
        var builder = AlertDialog.Builder(this);
        builder.setTitle(titulo)
        builder.setMessage(mensaje)
        builder.setPositiveButton("Aceptar"){
                dialog, _ ->
            dialog.dismiss()
        }
        var dialog = builder.create()
        dialog.show()
    }
    fun volver(view: View){
        var intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }
}
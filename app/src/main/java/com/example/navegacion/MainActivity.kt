package com.example.navegacion

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.net.URL

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val rvProductos = findViewById<RecyclerView>(R.id.rvProductos)
        rvProductos.layoutManager = LinearLayoutManager(this)
        
        obtenerProductos(rvProductos)
    }

    private fun obtenerProductos(recyclerView: RecyclerView) {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                // Se corrigió el espacio en la URL y se cambió a http como pediste originalmente
                val url = URL("https://clasespersonales.com/delizia/apiproductos.php")
                val connection = url.openConnection()
                connection.connectTimeout = 10000 // Tiempo de espera para conectar
                connection.readTimeout = 10000    // Tiempo de espera para leer datos
                connection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64)")
                
                val response = connection.getInputStream().bufferedReader().readText()

                val jsonArray = JSONArray(response)
                val listaProductos = mutableListOf<Producto>()

                for (i in 0 until jsonArray.length()) {
                    val obj = jsonArray.getJSONObject(i)
                    listaProductos.add(
                        Producto(
                            codpro = obj.optString("codpro", ""),
                            des = obj.optString("des", "Sin descripción"),
                            univen = obj.optString("univen", ""),
                            uniem = obj.optString("uniem", ""),
                            linea = obj.optString("linea", ""),
                            preciov = obj.optString("preciov", "0.00"),
                            costop = obj.optString("costop", "0.00"),
                            existencia = obj.optString("existencia", "0")
                        )
                    )
                }

                withContext(Dispatchers.Main) {
                    recyclerView.adapter = ProductoAdapter(listaProductos)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@MainActivity, "Error de conexión: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
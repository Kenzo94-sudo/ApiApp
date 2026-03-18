package com.example.app_recyclerrest.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.app_recyclerrest.R
import com.example.app_recyclerrest.databinding.ActivityMainBinding
import com.example.app_recyclerrest.retrofit.response.ResultPersonaje
import retrofit2.Call
import retrofit2.Callback
import com.example.app_recyclerrest.retrofit.RetrofitCliente
import com.example.app_recyclerrest.view.adapter.PersonajeAdapter
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.rvPersonaje.layoutManager = LinearLayoutManager(this)
        obtenerPersonajes()
    }

    private fun obtenerPersonajes() {
        val request: Call<ResultPersonaje> = RetrofitCliente.retrofitPersonajeServicio.obtenerPersonajes()
            request.enqueue(object : Callback<ResultPersonaje> {
                override fun onResponse(
                    call: Call<ResultPersonaje>,
                    response: Response<ResultPersonaje>
                ) {
                    val listPersonaje = response.body()!!.results
                    binding.rvPersonaje.adapter = PersonajeAdapter(listPersonaje)
                }

                override fun onFailure(
                    call: Call<ResultPersonaje?>?,
                    t: Throwable?
                ) {

                }
            })
    }
}
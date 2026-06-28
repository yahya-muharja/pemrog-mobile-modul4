package com.example.androidkotlinapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
/*import android.widget.Button
import android.widget.TextView --- Tanpa Library View Binding*/
import com.example.androidkotlinapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    /*private lateinit var tvCounter: TextView
    private lateinit var btnAddNumber: Button
    private lateinit var btnSubstractNumber: Button
    private lateinit var btnResetNumber: Button --- Tanpa Library View Binding*/

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        /*tvCounter = findViewById(R.id.tvCounter)
        btnAddNumber = findViewById(R.id.btnAddNumber)
        btnSubstractNumber = findViewById(R.id.btnSubstractNumber)
        btnResetNumber = findViewById(R.id.btnResetNumber) --- Tanpa Library View Binding*/

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

    binding.tvCounter.text = "1" //Menambahkan binding ke TextView
    }
    fun addNumber(v: View){
        val currVal = binding.tvCounter.text.toString().toInt()
        val nextVal = currVal + 1
        binding.tvCounter.text = nextVal.toString()
    }

    fun subtractNumber(v: View){
        val currVal = binding.tvCounter.text.toString().toInt()
        val nextVal = currVal - 1
        binding.tvCounter.text = nextVal.toString()
    }

    fun resetNumber(v: View){
        binding.tvCounter.text = "0"
    }
}
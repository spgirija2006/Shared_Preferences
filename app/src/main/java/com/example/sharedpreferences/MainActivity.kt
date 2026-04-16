package com.example.sharedpreferences

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var etName: EditText

    lateinit var etMessage: EditText
    lateinit var btCounter : Button
    lateinit var cbRememberMe: CheckBox
    var name: String ? = null
    var message : String?=null
    var count : Int=0
    var rememberMe: Boolean = false

    lateinit var sharedPreferences : SharedPreferences


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        etName=findViewById(R.id.etName)
        etMessage = findViewById(R.id.etMessage)
        btCounter=findViewById(R.id.btCounter)
        cbRememberMe = findViewById(R.id.cbRemeberMe)
        btCounter.setOnClickListener {
            count++
            btCounter.setText("" + count)
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onPause() {
        super.onPause()
        sharedPreferences = this.getSharedPreferences("saveData", Context.MODE_PRIVATE)
        name = etName.text.toString()
        message= etMessage.text.toString()
        rememberMe = cbRememberMe.isChecked
        val editor= sharedPreferences.edit()
        editor.putString("key_name",name)
        editor.putString("key_message",message)
        editor.putInt("key_count",count)
        editor.putBoolean("key_remeberMe",rememberMe!!)
        editor.apply()
        Toast.makeText(applicationContext , "your data is saved...", Toast.LENGTH_LONG).show()
    }

    override fun onResume() {
        super.onResume()
        sharedPreferences = this.getSharedPreferences("saveData", Context.MODE_PRIVATE)
        name = sharedPreferences.getString("key_name",null)
        message = sharedPreferences.getString("key_message",null)
        count = sharedPreferences.getInt("key_count",0)
        rememberMe = sharedPreferences.getBoolean("key_rememberMe",false)

        etName.setText(name)
        etMessage.setText(message)
        btCounter.setText(""+count)
        cbRememberMe.isChecked = rememberMe




    }
}
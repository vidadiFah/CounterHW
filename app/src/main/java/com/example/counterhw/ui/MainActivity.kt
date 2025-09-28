package com.example.counterhw.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.counterhw.R
import com.example.counterhw.data.local.pref.Pref
import com.example.counterhw.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var pref: Pref

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        pref = Pref(this)

        var counter: Int = pref.getCounter()
        binding.tvCounter.text = counter.toString()

        var isReversed: Boolean = pref.getIsReversed()

        binding.btnAdd.setOnClickListener {
            if (isReversed){
                counter--
                binding.tvCounter.text = counter.toString()
                pref.saveCounter(counter)
                if (counter == 0){
                    isReversed = false
                }
                pref.saveIsReversed(isReversed)
            } else {
                counter++
                binding.tvCounter.text = counter.toString()
                pref.saveCounter(counter)
                if (counter >= 10){
                    isReversed = true
                }
                pref.saveIsReversed(isReversed)
            }
        }

    }
}
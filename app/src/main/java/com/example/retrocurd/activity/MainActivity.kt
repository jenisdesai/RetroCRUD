package com.example.retrocurd.activity

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment
import com.example.retrocurd.R
import com.example.retrocurd.databinding.ActivityMainBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val callback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {

                val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment

                val navController = navHostFragment.navController

                if (navController.currentDestination?.id !=
                    R.id.productListFragment
                ) {

                    navController.navigateUp()

                } else {

                    MaterialAlertDialogBuilder(this@MainActivity)
                        .setTitle("Exit")
                        .setMessage("Are you sure you want to exit?")
                        .setNegativeButton("Cancel", null)
                        .setPositiveButton("Yes") { _, _ ->
                            finish()
                        }
                        .show()
                }
            }
        }

        onBackPressedDispatcher.addCallback(this, callback)
    }
}

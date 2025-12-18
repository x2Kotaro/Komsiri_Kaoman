package com.komsiri.a13_komsiri

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var bottomNavigation: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        bottomNavigation = findViewById(R.id.bottom_navigation)

        // ตั้งค่า Fragment เริ่มต้น
        if (savedInstanceState == null) {
            loadFragment(AddProductFragment())
        }

        // จัดการเมื่อกดเมนู
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_add -> {
                    loadFragment(AddProductFragment())
                    true
                }
                R.id.navigation_products -> {
                    loadFragment(ProductsFragment())
                    true
                }
                R.id.navigation_exit -> {
                    // ออกจากโปรแกรม
                    finish()
                    true
                }
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
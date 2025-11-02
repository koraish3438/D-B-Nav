package com.example.dbnav

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.dbnav.Fragment.HomeFragment
import com.example.dbnav.Fragment.ProfileFragment
import com.example.dbnav.Fragment.SettingFragment
import com.example.dbnav.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.topAppBar)

        binding.topAppBar.setNavigationOnClickListener { 
            binding.drawerLayout.open()
        }

        binding.bottomNav.setOnItemSelectedListener { menuItem ->
            when(menuItem.itemId){
                R.id.homeFragment -> loadFragment(HomeFragment())
                R.id.profileFragment -> loadFragment(ProfileFragment())
                R.id.settingFragment -> loadFragment(SettingFragment())
            }
            true
        }

        binding.navView.setNavigationItemSelectedListener { menuItem ->
            when(menuItem.itemId){
                R.id.homeFragment -> {
                    loadFragment(HomeFragment())
                    binding.bottomNav.selectedItemId = R.id.homeFragment
                }
                R.id.profileFragment -> {
                    loadFragment(ProfileFragment())
                    binding.bottomNav.selectedItemId = R.id.profileFragment
                }
                R.id.settingFragment -> {
                    loadFragment(SettingFragment())
                    binding.bottomNav.selectedItemId = R.id.settingFragment
                }
            }
            binding.drawerLayout.close()
            true
        }
    }

    private fun loadFragment(fragment: Fragment){
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}

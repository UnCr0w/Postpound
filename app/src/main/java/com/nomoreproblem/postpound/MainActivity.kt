package com.nomoreproblem.postpound

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import androidx.fragment.app.Fragment
import com.nomoreproblem.postpound.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    val fragments: ArrayList<Fragment> = ArrayList();

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        fragments.add(HomeFragment())
        fragments.add(SearchFragment())
        fragments.add(CreatePostFragment())
        fragments.add(ChatFragment())
        fragments.add(ProfileFragment())

        binding.viewPager.adapter = ViewPagerAdapter(this, fragments);
        // 1. Update bottom nav icon when swiping ViewPager2
        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                binding.bottomNavigationView.selectedItemId =
                    binding.bottomNavigationView.menu.getItem(position).itemId
            }
        })

        // 2. Switch ViewPager2 page when tapping a bottom nav item
        binding.bottomNavigationView.setOnItemSelectedListener {
            binding.viewPager.currentItem = when (it.itemId) {
                R.id.nav_posts -> 0
                R.id.nav_search -> 1
                R.id.nav_create -> 2
                R.id.nav_chat -> 3
                R.id.nav_profile -> 4
                else -> 0
            }
            true
        }
    }
}
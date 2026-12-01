package com.nomoreproblem.postpound

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import androidx.fragment.app.Fragment
import com.nomoreproblem.postpound.databinding.ActivityMainBinding
import android.content.SharedPreferences
import android.content.Intent
import android.content.Context
import androidx.core.os.BundleCompat

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    companion object {
        val ACCOUNT = "account_login";
        const val THEME_PREFS = "com.nomoreproblem.postpound.THEME_PREFS"
    }

    var account: ClassUsers? = null
    val fragments: ArrayList<Fragment> = ArrayList();

    fun readThemePrefs(): Int {
        val sharedFile = THEME_PREFS

        val shared: SharedPreferences = getSharedPreferences(sharedFile, Context.MODE_PRIVATE )

        return shared.getInt(MainActivity.THEME_PREFS,AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        AppCompatDelegate.setDefaultNightMode(readThemePrefs())
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        account = intent.getParcelableExtra(ACCOUNT, ClassUsers::class.java)
        //account = BundleCompat.getParcelable(it, ACCOUNT, ClassUser::class.java) as ClassUsers

        if(account == null){
            val intent = Intent (this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        fragments.add(HomeFragment());
        fragments.add(ChatFragment());
        fragments.add(ProfileFragment());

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


<<<<<<< HEAD
}
=======
}
>>>>>>> 7151c88f5cf684261b302c6356f03ca98526018c

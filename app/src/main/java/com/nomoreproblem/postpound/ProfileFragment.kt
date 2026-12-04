package com.nomoreproblem.postpound

import android.content.Context
import android.content.SharedPreferences
import android.content.res.Configuration
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_NO
import androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_YES
import androidx.core.os.BundleCompat
import androidx.fragment.app.Fragment
import com.nomoreproblem.postpound.MainActivity.Companion.ACCOUNT
import com.nomoreproblem.postpound.MainActivity.Companion.THEME_PREFS
import com.nomoreproblem.postpound.MainActivity.Companion.account
import com.nomoreproblem.postpound.databinding.FragmentProfileBinding
import com.squareup.picasso.Picasso

class ProfileFragment : Fragment() {

        private lateinit var binding: FragmentProfileBinding
        private var account: ClassUsers? = null

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            account = arguments?.let {
                BundleCompat.getSerializable(it, MainActivity.ACCOUNT, ClassUsers::class.java)
            }
        }
        fun saveThemePrefs(value: Int ){
            val sharedFile = MainActivity.THEME_PREFS

            val shared: SharedPreferences = requireContext().getSharedPreferences(sharedFile, Context.MODE_PRIVATE )

            val editor:SharedPreferences.Editor = shared.edit()
            editor.putInt(MainActivity.THEME_PREFS, value)
            editor.apply()
        }
        private val presetNames = listOf(
            "Select Avatar Preset...",
            "Avatar 1",
            "Avatar 2",
            "Avatar 3",
            "Avatar 4",
            "Avatar 5"
        )

        private val presetUrls = listOf(
            "",
            "https://i.pravatar.cc/300?img=1",
            "https://i.pravatar.cc/300?img=2",
            "https://i.pravatar.cc/300?img=3",
            "https://i.pravatar.cc/300?img=4",
            "https://i.pravatar.cc/300?img=5"
        )

        private var selectedAvatarUrl: String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }


        override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
            super.onViewCreated(view, savedInstanceState)

            val shared = requireContext().getSharedPreferences("postpound_prefs", Context.MODE_PRIVATE)
            selectedAvatarUrl = shared.getString("profile_picture", "").orEmpty()

            // Load saved profile data, defaulting to the logged-in account
            account?.let { user ->
                binding.editEmail.setText(account?.email)
                binding.editFullname.setText(account?.username)
//
//                binding.editEmail.setText(shared.getString("email", user.email))
//                binding.editFullname.setText(shared.getString("fullname", user.username))

                if(account?.profile_picture != "" || account?.profile_picture != null){
                    Picasso.get()
                        .load(account?.profile_picture)
                        .placeholder(R.drawable.outline_account_circle_24)
                        .error(R.drawable.outline_account_circle_24)
                        .into(binding.imgAvatar)
                }
                Picasso.get()
                    .load(selectedAvatarUrl.takeIf { it.isNotBlank() })
                    .placeholder(R.drawable.outline_account_circle_24)
                    .error(R.drawable.outline_account_circle_24)
                    .into(binding.imgAvatar)
            }

            // Setup Spinner for preset avatars
            val adapter = ArrayAdapter(
                requireContext(),
                android.R.layout.simple_spinner_item,
                presetNames
            )
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spAvatarPreset.adapter = adapter

            binding.spAvatarPreset.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                    if (position == 0) return

                    selectedAvatarUrl = presetUrls[position]
                    Picasso.get()
                        .load(selectedAvatarUrl)
                        .placeholder(R.drawable.outline_account_circle_24)
                        .error(R.drawable.outline_account_circle_24)
                        .into(binding.imgAvatar)
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {}
            }

            // Save changes when UPDATE PROFILE is clicked
            binding.btnUpdateProfile.setOnClickListener {
                val email = binding.editEmail.text.toString().trim()
                val fullname = binding.editFullname.text.toString().trim()

                shared.edit()
                    .putString("email", email)
                    .putString("fullname", fullname)
                    .putString("profile_picture", selectedAvatarUrl)
                    .apply()

                Toast.makeText(requireContext(), "Profile updated!", Toast.LENGTH_SHORT).show()
            }

            updateThemeButton()

            binding.btnToggleTheme.setOnClickListener {
                val newMode = if (isDarkModeActive()) {
                    AppCompatDelegate.MODE_NIGHT_NO
                } else {
                    AppCompatDelegate.MODE_NIGHT_YES
                }
                saveThemePrefs(newMode)
                AppCompatDelegate.setDefaultNightMode(newMode)

                Log.d("THEME", newMode.toString())
            }
        }
        private fun isDarkModeActive(): Boolean {
            val currentNightMode =
                requireContext().resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
            return currentNightMode == Configuration.UI_MODE_NIGHT_YES
        }

        private fun updateThemeButton() {
            if (isDarkModeActive()) {
                binding.btnToggleTheme.setIconResource(R.drawable.ic_light_mode_toggle)
            } else {
                binding.btnToggleTheme.setIconResource(R.drawable.ic_dark_mode_toggle)
            }
        }
        companion object {
            fun newInstance(account: ClassUsers?): ProfileFragment {
                return ProfileFragment().apply {
                    arguments = Bundle().apply {
                        putSerializable(MainActivity.ACCOUNT, MainActivity.account)
                    }
                }
            }
        }

    }
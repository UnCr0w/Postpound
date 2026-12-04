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
import androidx.core.os.BundleCompat
import androidx.fragment.app.Fragment
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.nomoreproblem.postpound.databinding.FragmentProfileBinding
import com.squareup.picasso.Picasso
import org.json.JSONObject

class ProfileFragment : Fragment() {

    private lateinit var binding: FragmentProfileBinding
    private var account: ClassUsers? = null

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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            account = BundleCompat.getSerializable(
                requireArguments(),
                MainActivity.ACCOUNT,
                ClassUsers::class.java
            )
        }
    }

    fun saveThemePrefs(value: Int) {
        val sharedFile = MainActivity.THEME_PREFS
        val shared: SharedPreferences = requireContext().getSharedPreferences(sharedFile, Context.MODE_PRIVATE)
        val editor: SharedPreferences.Editor = shared.edit()
        editor.putInt(MainActivity.THEME_PREFS, value)
        editor.apply()
    }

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
        val currentUser = if (account != null) account else MainActivity.account

       // selectedAvatarUrl = shared.getString("profile_picture", "").orEmpty()

        // Load saved profile data, defaulting to the logged-in account
//
//                binding.editEmail.setText(shared.getString("email", user.email))
//                binding.editFullname.setText(shared.getString("fullname", user.username))
        if (currentUser != null) {
            binding.editEmail.setText(currentUser.email)
            binding.editFullname.setText(currentUser.username)
            val currentAvatar = currentUser.profile_picture
            if (currentAvatar != null && currentAvatar.isNotEmpty()) {
                binding.editAvatarUrl.setText(currentAvatar)
                Picasso.get()
                    .load(currentAvatar)
                    .resize(300, 300)
                    .centerCrop()
                    .placeholder(R.drawable.outline_account_circle_24)
                    .error(R.drawable.outline_account_circle_24)
                    .into(binding.imgAvatar)
            }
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
                if (position > 0) {
                    val chosenUrl = presetUrls[position]
                    binding.editAvatarUrl.setText(chosenUrl)
                    Picasso.get()
                        .load(chosenUrl)
                        .resize(300, 300)
                        .centerCrop()
                        .placeholder(R.drawable.outline_account_circle_24)
                        .error(R.drawable.outline_account_circle_24)
                        .into(binding.imgAvatar)
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        // Send changes to server and save locally when UPDATE PROFILE is clicked
        binding.btnUpdateProfile.setOnClickListener {
            val email = binding.editEmail.text.toString().trim()
            val fullname = binding.editFullname.text.toString().trim()
            val password = binding.editPassword.text.toString().trim()
            val avatarUrl = binding.editAvatarUrl.text.toString().trim()

            if (currentUser == null) {
                Toast.makeText(requireContext(), "User session not found", Toast.LENGTH_SHORT).show()
            } else if (email.isEmpty() || fullname.isEmpty()) {
                Toast.makeText(requireContext(), "Email and name cannot be empty", Toast.LENGTH_SHORT).show()
            } else {
                binding.btnToggleTheme.setIconResource(R.drawable.ic_dark_mode_toggle)
            }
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

    private fun updateProfileOnServer(
        user: ClassUsers,
        username: String,
        email: String,
        password: String,
        avatarUrl: String,
        shared: SharedPreferences
    ) {
        val url = "http://20.189.120.53/postpound/update_profile.php"
        val queue = Volley.newRequestQueue(requireContext())

        val stringRequest = object : StringRequest(
            Request.Method.POST,
            url,
            { response ->
                try {
                    val jsonObject = JSONObject(response)
                    if (jsonObject.getString("result") == "SUCCESS") {
                        // Sync in-memory user object so Threads and Posts tabs update immediately
                        user.username = username
                        user.email = email
                        user.profile_picture = avatarUrl
                        MainActivity.account = user

                        // Refresh top avatar circle with whatever preset or custom link was saved
                        if (avatarUrl.isNotEmpty()) {
                            Picasso.get()
                                .load(avatarUrl)
                                .resize(300, 300)
                                .centerCrop()
                                .placeholder(R.drawable.outline_account_circle_24)
                                .error(R.drawable.outline_account_circle_24)
                                .into(binding.imgAvatar)
                        } else {
                            binding.imgAvatar.setImageResource(R.drawable.outline_account_circle_24)
                        }

                        // Update local SharedPreferences
                        val editor = shared.edit()
                        editor.putString("email", email)
                        editor.putString("fullname", username)
                        editor.putString("profile_picture", avatarUrl)
                        editor.apply()

                        binding.editPassword.setText("")
                        Toast.makeText(requireContext(), "Profile updated!", Toast.LENGTH_SHORT).show()
                    } else {
                        val msg = jsonObject.optString("message", "Failed to update profile")
                        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Log.e("POSTPOUND_JSON", "Parse error: ${e.message}")
                }
            },
            { error ->
                Log.e("POSTPOUND_VOLLEY", "Volley error: ${error.message}")
                Toast.makeText(requireContext(), "Failed to connect to server", Toast.LENGTH_SHORT).show()
            }
        ) {
            override fun getParams(): MutableMap<String, String> {
                return hashMapOf(
                    "user_id" to user.user_id.toString(),
                    "username" to username,
                    "email" to email,
                    "password" to password,
                    "profile_picture" to avatarUrl
                )
            }
        }

        queue.add(stringRequest)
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

//    companion object {
//        fun newInstance(account: ClassUsers?): ProfileFragment {
//            val fragment = ProfileFragment()
//            val args = Bundle()
//            args.putSerializable(MainActivity.ACCOUNT, account)
//            fragment.arguments = args
//            return fragment
//        }
//    }

    companion object {
        fun newInstance(account: ClassUsers?): ProfileFragment {
            return ProfileFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(MainActivity.ACCOUNT, MainActivity.account)
                }
            }
            //updateProfileOnServer(currentUser, fullname, email, password, avatarUrl, shared)
        }
    }
}
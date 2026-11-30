package com.nomoreproblem.postpound

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.nomoreproblem.postpound.databinding.FragmentProfileBinding
import com.squareup.picasso.Picasso

class ProfileFragment : Fragment() {
    private lateinit var binding: FragmentProfileBinding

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

        Picasso.get()
            .load("https://picsum.photos/seed/profile1/400/400")
            .into(binding.imgAvatar)

        binding.btnUpdateProfile.setOnClickListener {
            val fullname = binding.editFullname.text.toString()
            binding.txtProfileTitle.text = fullname
            Toast.makeText(activity, "Profile updated!", Toast.LENGTH_SHORT).show()
        }

    }
}
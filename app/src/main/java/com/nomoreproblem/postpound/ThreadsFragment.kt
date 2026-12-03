package com.nomoreproblem.postpound

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.nomoreproblem.postpound.databinding.FragmentThreadsBinding

class ThreadsFragment : Fragment() {

    private lateinit var binding: FragmentThreadsBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentThreadsBinding.inflate(inflater, container, false)
        return binding.root
    }
}
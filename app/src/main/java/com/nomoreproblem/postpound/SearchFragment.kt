package com.nomoreproblem.postpound

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.nomoreproblem.postpound.databinding.FragmentSearchBinding

class SearchFragment : Fragment() {

    private lateinit var binding: FragmentSearchBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // unfinished Search engine needs php and login info
        binding.btnSearch.setOnClickListener {
            val query = binding.editSearch.text.toString().trim()
            binding.txtSearchResult.text = if (query.isEmpty()) {
                "Please type something to search."
            } else {
                "Searching for: $query"
            }
        }
    }
}
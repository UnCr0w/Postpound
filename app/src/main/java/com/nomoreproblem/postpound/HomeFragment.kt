package com.nomoreproblem.postpound

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.nomoreproblem.postpound.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private val samplePosts = ArrayList<FeedPost>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val samplePosts = ArrayList<FeedPost>()

        samplePosts.add(
            FeedPost(
                username = "finn_dev",
                location = "Surabaya",
                imageUrl = "https://picsum.photos/seed/post1/800/800",
                caption = "Sonion Rings",
                likes = 12,
                isLiked = false
            )
        )
        samplePosts.add(
            FeedPost(
                username = "ubaya_coder",
                location = "Brimingham",
                imageUrl = "https://picsum.photos/seed/post2/800/800",
                caption = "Brah This Lowkey Fire!!!!",
                likes = 45,
                isLiked = false
            )
        )
        samplePosts.add(
            FeedPost(
                username = "coffee_hunter",
                location = "Wesker",
                imageUrl = "https://picsum.photos/seed/post3/800/800",
                caption = "Mountain Tops",
                likes = 89,
                isLiked = false
            )
        )
        samplePosts.add(
            FeedPost(
                username = "travel_eastjava",
                location = "Mount Bromo",
                imageUrl = "https://picsum.photos/seed/post4/800/800",
                caption = "Best Place On Earth LOLLL",
                likes = 230,
                isLiked = false
            )
        )

        binding.rvReels.layoutManager = LinearLayoutManager(activity)
        binding.rvReels.setHasFixedSize(true)
        binding.rvReels.adapter = FeedPostAdapter(samplePosts)
    }
}
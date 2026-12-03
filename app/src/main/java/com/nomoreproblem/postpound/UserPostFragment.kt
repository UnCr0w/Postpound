package com.nomoreproblem.postpound

import android.os.Build
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.nomoreproblem.postpound.databinding.ItemReelBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER

private const val USERPOST = "user_post"
private const val CHOSENPOST = "chosen_post"
private const val POSITION = "index"
private const val USERPOSTLIKE = "user_post_like"

/**
 * A simple [Fragment] subclass.
 * Use the [UserPostFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class UserPostFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var userPost: ArrayList<ClassFeedPost>? = null
    private var chosenPost: ClassFeedPost? = null
    private var index: Int = 0
    private var userPostLike: ArrayList<Int>? = null

    private lateinit var binding : ItemReelBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        arguments?.let {
            if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                userPost = requireArguments().getSerializable(
                    USERPOST,
                    ArrayList::class.java
                ) as? ArrayList<ClassFeedPost>

                chosenPost = requireArguments().getSerializable(
                    CHOSENPOST,
                    ClassFeedPost::class.java
                ) as ClassFeedPost

                index = requireArguments().getInt(POSITION, 0)

                userPostLike = requireArguments().getSerializable(
                    USERPOSTLIKE,
                    ArrayList::class.java
                ) as? ArrayList<Int>

            } else {
                userPost = requireArguments().getSerializable(USERPOST) as ArrayList<ClassFeedPost>
                chosenPost = requireArguments().getSerializable(CHOSENPOST) as ClassFeedPost
                index = requireArguments().getInt(POSITION)
                userPostLike = requireArguments().getSerializable(USERPOSTLIKE) as ArrayList<Int>
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = ItemReelBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment UserPostFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(
            userpost: ArrayList<ClassFeedPost>?,
            chosenpost: ClassFeedPost?,
            index: Int,
            userPostLike: ArrayList<Int>?) =
            UserPostFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(USERPOST, userpost)
                    putSerializable(CHOSENPOST, chosenpost)
                    putInt(POSITION, index)
                    putSerializable(USERPOSTLIKE, userPostLike)
                }
            }
    }
}
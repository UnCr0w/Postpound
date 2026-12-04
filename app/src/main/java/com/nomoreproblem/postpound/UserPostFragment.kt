package com.nomoreproblem.postpound

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.nomoreproblem.postpound.databinding.ItemReelBinding
import com.squareup.picasso.Picasso

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER

private const val USER = "user"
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
    private var user: ClassUsers? = null
    private var userPost: ArrayList<ClassFeedPost>? = null
    private var chosenPost: ClassFeedPost? = null
    private var index: Int = 0
    private var userPostLike: ArrayList<Int>? = null

    private lateinit var binding : ItemReelBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        arguments?.let {
            if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                user = requireArguments().getSerializable(
                    USER,
                    ClassUsers::class.java
                )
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
        var isLiked : Boolean = false

        binding.BoderCard.setScaleX(0.8f)
        binding.BoderCard.setScaleY(0.8f)
        binding.BoderCard.setTranslationY(200f)

        binding.Card.setScaleX(0.9f)
        binding.Card.setScaleY(0.9f)

        binding.txtUsername.text = user?.username
        binding.txtLocation.text = chosenPost?.location
        binding.txtLikeCount.text = "${chosenPost?.likes} likes"
        binding.txtCaption.text = "${user?.username} ${chosenPost?.caption}"

        Picasso.get()
            .load(chosenPost?.image_url)
            .fit()
            .centerCrop()
            .into(binding.imgReelMedia)

        Picasso.get()
            .load(user?.profile_picture)
            .fit()
            .centerCrop()
            .into(binding.imgAvatar)

        userPostLike?.let{ likes ->
            var i = 0
            while(i < likes.count()){
                if(likes[i] == chosenPost?.post_id){
                    //bikin heart nya merah how?
                    binding.btnLike.setImageResource(com.nomoreproblem.postpound.R.drawable.baseline_favorite_24)
                    isLiked = true
                }
                i++
            }
        }


//        binding.imgAvatar.setOnClickListener {
//            onUserClick(user)
//        }

        binding.btnLike.setOnClickListener {
            isLiked = !isLiked
            val q = Volley.newRequestQueue(requireContext())
            var url = "";

            if (isLiked) {
                chosenPost?.likes += 1
                url = "http://20.189.120.53/postpound/insert_post_likes.php"
                binding.btnLike.setImageResource(com.nomoreproblem.postpound.R.drawable.baseline_favorite_24)
            } else {
                chosenPost?.likes -= 1
                url = "http://20.189.120.53/postpound/delete_post_likes.php"
                binding.btnLike.setImageResource(com.nomoreproblem.postpound.R.drawable.baseline_favorite_border_24)
            }

            binding.txtLikeCount.text = "${chosenPost?.likes} likes"
            val stringRequest = object : StringRequest(
                Request.Method.POST,
                url,
                Response.Listener {
                    Log.d("cekparams", it)
                },
                Response.ErrorListener {
                    Log.d("cekparams", it.message.toString())
                }
            ) {
                override fun getParams() = hashMapOf(
                    "user_id" to MainActivity.account?.user_id.toString(),
                    "post_id" to chosenPost?.post_id.toString()
                )
            }
            q.add(stringRequest)
        }

        binding.btnShare.setOnClickListener {
            val sendIntent = Intent()
            sendIntent.action = Intent.ACTION_SEND
            sendIntent.putExtra(Intent.EXTRA_TEXT, "${user?.username}: ${chosenPost?.caption}")
            sendIntent.type = "text/plain"

            val shareIntent = Intent.createChooser(sendIntent, "Share via")
            requireContext().startActivity(shareIntent)
        }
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
            user: ClassUsers?,
            userpost: ArrayList<ClassFeedPost>?,
            chosenpost: ClassFeedPost?,
            index: Int,
            userPostLike: ArrayList<Int>?) =
            UserPostFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(USER, user)
                    putSerializable(USERPOST, userpost)
                    putSerializable(CHOSENPOST, chosenpost)
                    putInt(POSITION, index)
                    putSerializable(USERPOSTLIKE, userPostLike)
                }
            }
    }
}
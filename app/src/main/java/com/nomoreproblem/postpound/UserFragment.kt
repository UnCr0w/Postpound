package com.nomoreproblem.postpound

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.os.BundleCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nomoreproblem.postpound.MainActivity.Companion.ACCOUNT
import com.nomoreproblem.postpound.MainActivity.Companion.account
import com.nomoreproblem.postpound.databinding.FragmentProfileBinding
import com.nomoreproblem.postpound.databinding.FragmentUserBinding
import com.squareup.picasso.Picasso
import org.json.JSONObject
import java.lang.Runnable

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER

private const val USER = "user_account"
private const val USERLIKES = "user_like"

/**
 * A simple [Fragment] subclass.
 * Use the [UserFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class UserFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private lateinit var binding: FragmentUserBinding
    private lateinit var userAdapter: UserProfileAdapter

    private var userAccount: ClassUsers? = null
    private val samplePosts = ArrayList<ClassFeedPost>()
    private val userFollow = ArrayList<Int>()
    private var userLike : ArrayList<Int>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                userAccount = requireArguments().getSerializable(
                    USER,
                    ClassUsers::class.java
                ) as ClassUsers


                userLike = requireArguments().getSerializable(
                    USERLIKES,
                    ArrayList::class.java
                ) as? ArrayList<Int>
            } else {
                userAccount = requireArguments().getSerializable(USER) as ClassUsers
            }
            //param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentUserBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var isFollowed : Boolean = false

        fetchPosts()
        fetchUserFollow {
            var i: Int = 0
            while(i < userFollow.count()){
                if(userAccount?.user_id == userFollow[i]){
                    isFollowed = true;
                    binding.btnFollow.setText("Followed")
                    break
                }
                i++
            }
        }

        binding.txtUsername.setText(userAccount?.username)
        binding.txtFollowers.setText(userAccount?.followers.toString())
        binding.txtFollowing.setText(userAccount?.following.toString())
        binding.txtBio.setText(userAccount?.bio)

        Picasso.get()
            .load(userAccount?.profile_picture)
            .fit()
            .centerCrop()
            .into(binding.imgProfilePicture)

        binding.btnFollow.setOnClickListener {
            isFollowed = !isFollowed

            val q = Volley.newRequestQueue(requireContext())
            var url = "";

            if (isFollowed) {
                userAccount?.followers += 1
                url = "http://20.189.120.53/postpound/insert_user_follow.php"
                binding.btnFollow.setText("Followed")
            } else {
                userAccount?.followers -= 1
                url = "http://20.189.120.53/postpound/delete_user_follow.php"
                binding.btnFollow.setText("Follow")
            }

            binding.txtFollowers.setText(userAccount?.followers.toString())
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
                    "follower_id" to MainActivity.account?.user_id.toString(),
                    "followee_id" to userAccount?.user_id.toString()
                )
            }
            q.add(stringRequest)
        }

        binding.btnMessage.setOnClickListener {
//            val isSentByMe = selectedChat.senderId == currentUserId
//            val otherUserId = if (isSentByMe) selectedChat.receiverId else selectedChat.senderId
//            val otherUserName = if (isSentByMe) selectedChat.receiverName else selectedChat.senderName
//            val otherUserAvatar = if (isSentByMe) selectedChat.receiverAvatar else selectedChat.senderAvatar
//
//            val intent = Intent(requireContext(), ChatDetailActivity::class.java).apply {
//                putExtra("CURRENT_USER_ID", userAccount?.user_id)
//                putExtra("OTHER_USER_ID", otherUserId)
//                putExtra("OTHER_USER_NAME", otherUserName)
//                putExtra("OTHER_USER_AVATAR", otherUserAvatar)
//            }
//            startActivity(intent)
        }

        userAdapter = UserProfileAdapter(samplePosts, userLike)
        {
            posts, post, index ->
            onPostClick(
            posts,
            post,
            index,
                userLike)
        }
        binding.rvPosts.layoutManager = GridLayoutManager(
            requireContext(),
            2
        )
        binding.rvPosts.setHasFixedSize(true)
        binding.rvPosts.adapter = userAdapter
    }

    override fun onResume() {
        super.onResume()
        fetchPosts()
        fetchUserFollow{}
    }

    private fun fetchPosts() {
        val url = "http://20.189.120.53/postpound/get_post.php"
        val queue = Volley.newRequestQueue(requireContext())

        val stringRequest = object : StringRequest(
            Request.Method.POST,
            url,
            { response ->
                try {
                    val jsonObject = JSONObject(response)
                    if (jsonObject.getString("result").lowercase() == "success") {
                        val dataArray = jsonObject.getJSONArray("data").toString()
                        val gson = Gson()
                        val listType = object : TypeToken<ArrayList<ClassFeedPost>>() {}.type
                        val fetchedPosts: ArrayList<ClassFeedPost> = gson.fromJson(dataArray, listType)

                        samplePosts.clear()
                        samplePosts.addAll(fetchedPosts)
                        userAdapter.notifyDataSetChanged()
                    } else {
                        val msg = jsonObject.optString("message", "No posts found")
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
            override fun getParams() = hashMapOf(
                "user_id" to userAccount?.user_id.toString()
            )
        }
        queue.add(stringRequest)
    }
    private fun fetchUserFollow(onFinished: () -> Unit) {
        val url = "http://20.189.120.53/postpound/get_user_follow.php"
        val queue = Volley.newRequestQueue(requireContext())

        val stringRequest = object : StringRequest(
            Request.Method.POST,
            url,
            { response ->
                try {
                    val jsonObject = JSONObject(response)
                    if (jsonObject.getString("result").lowercase() == "success") {
                        val dataArray = jsonObject.getJSONArray("data").toString()
                        val gson = Gson()
                        val listType = object : TypeToken<ArrayList<Int>>() {}.type
                        val fetchUserFollow: ArrayList<Int> = gson.fromJson(dataArray, listType)

                        userFollow.clear()
                        userFollow.addAll(fetchUserFollow)

                    } else {
                        val msg = jsonObject.optString("message", "No user follow found")
                        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Log.e("POSTPOUND_JSON", "Parse error: ${e.message}")
                    Toast.makeText(requireContext(), "Found Error", Toast.LENGTH_SHORT).show()
                }
                onFinished()
            },
            { error ->
                Log.e("POSTPOUND_VOLLEY", "Volley error: ${error.message}")
                Toast.makeText(requireContext(), "Failed to connect to server", Toast.LENGTH_SHORT).show()
                onFinished()
            }
        ) {
            override fun getParams() = hashMapOf(
                "user_id" to MainActivity.account?.user_id.toString()
            )
        }
        queue.add(stringRequest)
    }

    public fun onPostClick(
        userPost: ArrayList<ClassFeedPost>?,
        chosenPost: ClassFeedPost?,
        position: Int,
        userLike: ArrayList<Int>?){
        var detailPost = UserPostFragment.newInstance(userAccount, userPost, chosenPost, position, userLike)
        requireActivity().supportFragmentManager.beginTransaction().apply {
            add(R.id.fragmentContainer, detailPost)
            addToBackStack(null)
            commit()
        }
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment UserFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(account: ClassUsers?, userLike: ArrayList<Int>) =
            UserFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(USER, account)
                    putSerializable(USERLIKES, userLike)
                    //putString(ARG_PARAM2, param2)
                }
            }
    }
}
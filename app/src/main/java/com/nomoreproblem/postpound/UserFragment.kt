package com.nomoreproblem.postpound

import android.os.Build
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.BundleCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.nomoreproblem.postpound.MainActivity.Companion.ACCOUNT
import com.nomoreproblem.postpound.MainActivity.Companion.account
import com.nomoreproblem.postpound.databinding.FragmentProfileBinding
import com.nomoreproblem.postpound.databinding.FragmentUserBinding
import com.squareup.picasso.Picasso

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER

private const val USER = "user_account"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [UserFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class UserFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var user_account: ClassUsers? = null
    //private var param2: String? = null

    private lateinit var binding: FragmentUserBinding
    private lateinit var userAdapter: UserProfileAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                user_account = requireArguments().getSerializable(
                    "user_account",
                    ClassUsers::class.java
                ) as ClassUsers
            } else {
                user_account = requireArguments().getSerializable(USER) as ClassUsers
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

        binding.txtUsername.setText(user_account?.username)
        binding.txtFollowers.setText(user_account?.followers.toString())
        binding.txtFollowing.setText(user_account?.following.toString())
        binding.txtBio.setText(user_account?.bio)

        Picasso.get()
            .load(user_account?.profile_picture)
            .fit()
            .centerCrop()
            .into(binding.imgProfilePicture)

//
//        userAdapter = UserProfileAdapter()
//        binding.rvPosts.layoutManager = LinearLayoutManager(activity)
//        binding.rvPosts.setHasFixedSize(true)
//        binding.rvPosts.adapter = userAdapter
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
        fun newInstance(account: ClassUsers?) =
            UserFragment().apply {
                arguments = Bundle().apply {
                    putSerializable("user_account", account)
                    //putString(ARG_PARAM2, param2)
                }
            }
    }
}
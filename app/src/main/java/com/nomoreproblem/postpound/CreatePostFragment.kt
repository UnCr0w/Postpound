package com.nomoreproblem.postpound

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.os.BundleCompat
import androidx.fragment.app.Fragment
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.nomoreproblem.postpound.databinding.FragmentCreatePostBinding
import com.squareup.picasso.Picasso
import org.json.JSONObject
import android.content.Context
import android.view.inputmethod.InputMethodManager

class CreatePostFragment : Fragment() {

    private lateinit var binding: FragmentCreatePostBinding
    private var account: ClassUsers? = null
    var onPostCreated: (() -> Unit)? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        account = arguments?.let {
            BundleCompat.getSerializable(it, MainActivity.ACCOUNT, ClassUsers::class.java)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCreatePostBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Preview the image URL when the user leaves the Image URL field
        binding.edittxtImageUrl.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                val url = binding.edittxtImageUrl.text.toString().trim()
                if (url.isNotEmpty()) {
                    Picasso.get()
                        .load(url)
                        .placeholder(android.R.drawable.ic_menu_gallery)
                        .error(android.R.drawable.ic_dialog_alert)
                        .into(binding.imgPostPreview)
                }
            }
        }

        binding.btnSubmitPost.setOnClickListener {
            submitPost()
        }
    }

    private fun hideKeyboard() {
        val imm = requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(binding.root.windowToken, 0)
    }

    private fun submitPost() {
        val currentUser = MainActivity.account
        if (currentUser == null) {
            Toast.makeText(requireContext(), "User session not found", Toast.LENGTH_SHORT).show()
            return
        }
        val caption = binding.edittxtCaption.text.toString().trim()
        val imageUrl = binding.edittxtImageUrl.text.toString().trim()
        val location = binding.edittxtLocation.text.toString().trim()

        if (imageUrl.isEmpty() && caption.isEmpty()) {
            Toast.makeText(requireContext(), "Enter an image URL or caption", Toast.LENGTH_SHORT).show()
            return
        }

        binding.btnSubmitPost.isEnabled = false
        val url = "http://20.189.120.53/postpound/create_post.php"

        val request = object : StringRequest(
            Request.Method.POST,
            url,
            { response ->
                binding.btnSubmitPost.isEnabled = true
                try {
                    val json = JSONObject(response)
                    if (json.getString("result").lowercase() == "success") {
                        Toast.makeText(requireContext(), "Post published!", Toast.LENGTH_SHORT).show()
                        hideKeyboard()
                        onPostCreated?.invoke()
                        parentFragmentManager.popBackStack()
                    } else {
                        val msg = json.optString("message", "Failed to post")
                        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Parse error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            },
            { error ->
                binding.btnSubmitPost.isEnabled = true
                Toast.makeText(requireContext(), "Network error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        ) {
            override fun getParams(): MutableMap<String, String> {
                val params = HashMap<String, String>()
                params["user_id"] = currentUser.user_id.toString()
                params["caption"] = caption
                params["image_url"] = imageUrl
                params["location"] = location
                return params
            }
        }

        Volley.newRequestQueue(requireContext()).add(request)
    }

    companion object {
        fun newInstance(): CreatePostFragment {
            return CreatePostFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(MainActivity.ACCOUNT, MainActivity.account)
                }
            }
        }
    }
}
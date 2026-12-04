package com.nomoreproblem.postpound

import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.nomoreproblem.postpound.databinding.ItemReelBinding
import com.squareup.picasso.Picasso

class FeedPostAdapter(
    private val posts: ArrayList<ClassFeedPost>,
    private val users: ArrayList<ClassUsers>,
    private val userLike: ArrayList<Int>? = null,
    private val onUserClick: (ClassUsers?) -> Unit
) : RecyclerView.Adapter<FeedPostAdapter.PostViewHolder>() {

    class PostViewHolder(val binding: ItemReelBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemReelBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        var user: ClassUsers? = null
        var isLiked: Boolean = false

        var i: Int = 0
        while (i < users.count()) {
            if (users[i].user_id == post.user_id) {
                user = users[i]
                break
            }
            i++
        }

        var authorName = ""
        if (user != null) {
            authorName = user.username
        }

        holder.binding.txtUsername.text = authorName
        holder.binding.txtLocation.text = post.location
        holder.binding.txtLikeCount.text = "${post.likes} likes"
        holder.binding.txtCaption.text = "$authorName ${post.caption}"


        Picasso.get()
            .load(post.image_url)
            .fit()
            .centerCrop()
            .into(holder.binding.imgReelMedia)

        Picasso.get()
            .load(user?.profile_picture)
            .fit()
            .centerCrop()
            .into(holder.binding.imgAvatar)

        userLike?.let {
            i = 0
            while (i < userLike.count()) {
                if (userLike[i] == post.post_id) {
                    holder.binding.btnLike.setImageResource(com.nomoreproblem.postpound.R.drawable.baseline_favorite_24)
                    isLiked = true
                }
                i++
            }


            holder.binding.imgAvatar.setOnClickListener {
                onUserClick(user)
            }

            holder.binding.btnLike.setOnClickListener {
                isLiked = !isLiked
                val isLikedValue: String

                val q = Volley.newRequestQueue(holder.itemView.context)
                var url = ""

                if (isLiked) {
                    post.likes += 1
                    isLikedValue = "1"
                    url = "http://20.189.120.53/postpound/insert_post_likes.php"
                    holder.binding.btnLike.setImageResource(com.nomoreproblem.postpound.R.drawable.baseline_favorite_24)
                } else {
                    post.likes -= 1
                    isLikedValue = "0"
                    url = "http://20.189.120.53/postpound/delete_post_likes.php"
                    holder.binding.btnLike.setImageResource(com.nomoreproblem.postpound.R.drawable.baseline_favorite_border_24)
                }

                holder.binding.txtLikeCount.text = "${post.likes} likes"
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
                        "post_id" to post.post_id.toString()
                    )
                }
                q.add(stringRequest)
            }

            holder.binding.btnShare.setOnClickListener {
                var shareBody = "$authorName: ${post.caption}"
                val imageUrl: String? = post.image_url
                if (imageUrl != null && imageUrl.isNotEmpty()) {
                    shareBody = "$shareBody\n\n$imageUrl"
                }

                val sendIntent = Intent()
                sendIntent.action = Intent.ACTION_SEND
                sendIntent.putExtra(Intent.EXTRA_TEXT, shareBody)
                sendIntent.type = "text/plain"

                val shareIntent = Intent.createChooser(sendIntent, "Share via")
                holder.itemView.context.startActivity(shareIntent)
            }
        }
        val currentUserId = MainActivity.account?.user_id ?: 0
        if (post.user_id == currentUserId) {
            holder.binding.btnMessage.visibility = android.view.View.GONE
        } else {
            holder.binding.btnMessage.visibility = android.view.View.VISIBLE
            holder.binding.btnMessage.setOnClickListener {
                val context = holder.itemView.context
                val intent = Intent(context, ChatDetailActivity::class.java)
                intent.putExtra("CURRENT_USER_ID", currentUserId)
                intent.putExtra("OTHER_USER_ID", post.user_id)
                intent.putExtra("OTHER_USER_NAME", authorName)
                intent.putExtra("OTHER_USER_AVATAR", user?.profile_picture)
                context.startActivity(intent)
            }
        }
    }
    override fun getItemCount(): Int {
        return posts.size
    }
}
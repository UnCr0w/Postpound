package com.nomoreproblem.postpound

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.toolbox.StringRequest
import com.android.volley.Request
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nomoreproblem.postpound.databinding.ActivityLoginBinding
import org.json.JSONObject

class LoginActivity : AppCompatActivity() {

    var account : ClassUsers? = null;
    private lateinit var binding: ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val q = Volley.newRequestQueue(this)
            val url = "http://20.189.120.53/postpound/login.php"
            val stringRequest = object : StringRequest(
                Request.Method.POST,
                url,
                {
                    Log.d("apiresult", it)
                    val obj = JSONObject(it)
                    if(obj.getString("result").lowercase() == "success"){
                        val data = obj.getJSONObject("data")
                        val sType = object : TypeToken<ClassUsers>(){}.type
                        account = Gson().fromJson(data.toString(), sType) as ClassUsers

                        val intent = Intent (this, MainActivity::class.java)
                        intent.putSerializable(MainActivity.ACCOUNT, account)
                        startActivity(intent)
                        finish()

                    } else {
                        Toast.makeText(
                            this,
                            "Login Failed",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                {
                    Log.e("apiresult", it.message.toString())
                }
            ) {
                override fun getParams() = hashMapOf(
                    "email" to binding.txtInputEmail.text.toString(),
                    "password" to binding.txtInputPassword.text.toString()
                )
            }
            q.add(stringRequest)
        }

    }

//    companion object{
//        @JvmStatic
//        fun newInstance(act: ClassUsers ) =
//            LoginActivity().apply{
//                arguments = Bundle().apply {
//                    putParcelableArrayList(ACCOUNT, act)
//                }
//            }
//    }
}
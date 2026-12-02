package com.nomoreproblem.postpound

import android.app.DatePickerDialog
import android.content.Intent
import android.icu.util.Calendar
import android.os.Bundle
import android.util.Log
import android.view.KeyEvent
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nomoreproblem.postpound.databinding.ActivityRegisterBinding
import com.squareup.picasso.Picasso
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Locale

class RegisterActivity : AppCompatActivity() {

    var account : ClassUsers? = null;
    private lateinit var binding: ActivityRegisterBinding

    private fun showDialogDatePicker(){
        val calendar: Calendar = Calendar.getInstance()
        val year: Int = calendar.get(Calendar.YEAR)
        val month: Int = calendar.get(Calendar.MONTH)
        val day: Int = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(
            this,
            { _, selectedYear, selectedMonth, selectedDay ->
                val selectedDate = Calendar.getInstance()
                selectedDate.set(selectedYear, selectedMonth, selectedMonth)

                val displayFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                val displayDate = displayFormat.format(selectedDate.time)
                binding.txtInputBD.setText(displayDate)

                val storageFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                val storedDate = storageFormat.format(selectedDate.time)
                binding.txtInputBD.tag = storedDate
            },
            year,
            month,
            day
        )
        datePickerDialog.show()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.txtInputBD.setOnClickListener { showDialogDatePicker() }

        binding.btnRegister.setOnClickListener {
            val q = Volley.newRequestQueue(this)
            val url = "http://20.189.120.53/postpound/register.php"
            val stringRequest = object : StringRequest(
                Request.Method.POST,
                url,
                {
                    Log.d("apiresult", it)
                    val obj = JSONObject(it)
                    if(obj.getString("result").lowercase() == "success"){
                        var id = obj.getInt("user_id")
                        var user_email = binding.txtInputEmail.text.toString()
                        var user_name = binding.txtInputUsername.text.toString()
                        var dob = binding.txtInputBD.text.toString()
                        var profile_pic = binding.txtInputProfilePicture.text.toString()
                        var pw = binding.txtInputPassword.text.toString()

                        account = ClassUsers(id, user_name, user_email, dob, pw, "", 0, 0, profile_pic, "", "")
                        val intent = Intent (this, MainActivity::class.java)
                        intent.putExtra(MainActivity.ACCOUNT, account)
                        startActivity(intent)
                        finish()

                    } else {
                        Toast.makeText(
                            this,
                            obj.getString("message"),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                {
                    Toast.makeText(
                        this,
                        "Can not connect to API",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            ) {
                override fun getParams() = hashMapOf(
                    "email" to binding.txtInputEmail.text.toString(),
                    "username" to binding.txtInputUsername.text.toString(),
                    "dob" to binding.txtInputBD.text.toString(),
                    "profile_picture" to binding.txtInputProfilePicture.text.toString(),
                    "password" to binding.txtInputPassword.text.toString()
                )
            }
            q.add(stringRequest)
        }

        binding.btnLogin.setOnClickListener {
            val intent = Intent (this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.txtInputProfilePicture.setOnKeyListener { v, keycode, event ->
            if (keycode == KeyEvent.KEYCODE_ENTER) {
                val url = binding.txtInputProfilePicture.text.toString()
                val builder = Picasso.Builder (this)
                builder.listener{ picasso, uri, exception ->
                    exception.printStackTrace()
                }
                builder.build().load(url).into(binding.imgProfilePicture)
            }
            true
        }
    }
}
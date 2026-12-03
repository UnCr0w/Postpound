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
                selectedDate.set(selectedYear, selectedMonth, selectedDay)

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
                { response ->
                    Log.d("apiresult", response)
                    val obj = JSONObject(response)
                    if (obj.getString("result").lowercase() == "success") {
                        val id = obj.getInt("user_id")
                        val user_email = binding.txtInputEmail.text.toString()
                        val user_name = binding.txtInputUsername.text.toString()
                        val dob = formatDateForMySql(binding.txtInputBD.text.toString())
                        val profile_pic = binding.txtInputProfilePicture.text.toString()
                        val pw = binding.txtInputPassword.text.toString()

                        account = ClassUsers(
                            id,
                            user_name,
                            user_email,
                            dob,
                            pw,
                            "",
                            0,
                            0,
                            profile_pic,
                            "",
                            "")
                        val intent = Intent (this, MainActivity::class.java)

                        intent.putExtra(MainActivity.ACCOUNT, account)
                        startActivity(intent)
                        finish()
                    } else {
                        Toast.makeText(this, obj.getString("message"), Toast.LENGTH_SHORT).show()
                    }
                },
                { error ->
                    val body = error.networkResponse?.data?.let { String(it, Charsets.UTF_8) }
                    Log.e("apiresult", "Status: ${error.networkResponse?.statusCode}, Body: $body", error)
                    Toast.makeText(this, "Can not connect to API", Toast.LENGTH_SHORT).show()
                }
            ) {

                override fun getParams(): MutableMap<String, String> {
                    val mysqlDob = binding.txtInputBD.tag?.toString()
                        ?: formatDateForMySql(binding.txtInputBD.text.toString())

                    return hashMapOf(
                        "username" to binding.txtInputUsername.text.toString(),
                        "email" to binding.txtInputEmail.text.toString(),
                        "dob" to mysqlDob,
                        "profile_picture" to binding.txtInputProfilePicture.text.toString(),
                        "password" to binding.txtInputPassword.text.toString()
                    )
                }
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

    private fun formatDateForMySql(rawDate: String): String {
        return try {
            val inputFormat = java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.US)
            val outputFormat = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US)
            val parsed = inputFormat.parse(rawDate)
            if (parsed != null) outputFormat.format(parsed) else rawDate
        } catch (e: Exception) {
            rawDate
        }
    }
}
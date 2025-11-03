package com.imperialmediallc.budgeteer

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.fragment.app.commit
import androidx.fragment.app.replace
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    private var toggleVal = 1
    // 0/false - log in text, 1/true - sign up text

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()

        supportFragmentManager.setFragmentResultListener("login_request", this) { requestKey, bundle ->
            val list = bundle.getStringArrayList("login_data")
            if (list != null) {
                val email = list[0]
                val pass = list[1]
                val method = list[2]

                if (method == "true") {
                    auth.createUserWithEmailAndPassword(email, pass)
                        .addOnCompleteListener(this) { task ->
                            if (task.isSuccessful) {
                                startActivity(Intent(applicationContext, MainActivity::class.java))
                            } else {
                                snacky("cant sign up")
                            }
                        }
                } else if (method == "false") {
                    auth.signInWithEmailAndPassword(email, pass)
                        .addOnCompleteListener(this) { task ->
                            if (task.isSuccessful) {
                                startActivity(Intent(applicationContext, MainActivity::class.java))
                            } else {
                                snacky("cant log in")
                            }
                        }
                }


            } else {
                snacky("Error")
            }
        }

        val toggle: Button = findViewById(R.id.toggle_button)
        val guest: Button = findViewById(R.id.guest_button)

        toggle.setOnClickListener {
            if (toggleVal == 1) {
                toggle.setText(R.string.login_button)
                switchFragment(true)
                toggleVal = 0
            } else {
                toggle.setText(R.string.signup_button)
                switchFragment(false)
                toggleVal = 1
            }


        }

        guest.setOnClickListener {
            snacky("Guest, log out")
        }
    }

    private fun switchFragment(i: Boolean) {
        supportFragmentManager.beginTransaction()
        supportFragmentManager.commit {
            setReorderingAllowed(true)
            if (i) {
                replace<SignupFragment>(R.id.fragmentContainerView)
            } else {
                replace<LoginFragment>(R.id.fragmentContainerView)
            }
        }
    }

    private fun snacky(text: String) {
        val snack = Snackbar.make(findViewById(R.id.login_view), text, 3000)
        snack.show()
    }


}
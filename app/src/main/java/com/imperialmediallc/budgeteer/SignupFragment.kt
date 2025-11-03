package com.imperialmediallc.budgeteer

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.core.os.bundleOf
import com.google.android.material.snackbar.Snackbar

class SignupFragment : Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_signup, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val fullName: EditText = view.findViewById(R.id.full_name)
        val emailAddress: EditText = view.findViewById(R.id.email_signup)
        val password: EditText = view.findViewById(R.id.password_signup)
        val cpassword: EditText = view.findViewById(R.id.confirm_password)
        val button: Button = view.findViewById(R.id.signup_button)

        button.setOnClickListener {
            val email = emailAddress.text.toString()
            val pass = password.text.toString()
            val cpass = cpassword.text.toString()

            if (email !== "" && pass !== "" && cpass !== "") {
                if (pass !== cpass) {
                    val snack = Snackbar.make(view.findViewById(R.id.login_view), R.string.password_mismatch, 5000)
                    snack.show()
                } else {
                    val list = arrayListOf(email, password, "true")
                    parentFragmentManager.setFragmentResult("login_request", bundleOf("login_data" to list))
                }
            }
        }
    }
}
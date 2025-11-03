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

class LoginFragment : Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val emailText: EditText = view.findViewById(R.id.email_login)
        val passwordText: EditText = view.findViewById(R.id.password_login)
        val button: Button = view.findViewById(R.id.login_button)

        button.setOnClickListener {
            val email = emailText.text.toString()
            val password = passwordText.text.toString()

            val list = arrayListOf(email, password, "false")
            parentFragmentManager.setFragmentResult("login_request", bundleOf("login_data" to list))
        }
    }
}
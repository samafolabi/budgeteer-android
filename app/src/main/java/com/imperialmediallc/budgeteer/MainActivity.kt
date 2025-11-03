package com.imperialmediallc.budgeteer

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database
import com.google.firebase.database.getValue

class MainActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: DatabaseReference
    private lateinit var ref: DatabaseReference

    var dataset = mutableMapOf<String?, Budget?>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        auth = FirebaseAuth.getInstance()
        db = Firebase.database.getReference("budgeteer")

        val currentUser = auth.currentUser

        if (currentUser == null) {
            startActivity(Intent(applicationContext, LoginActivity::class.java))
            return
        }

        ref = db.child("users").child(currentUser.uid)

        dataset.put("ddd", null)
        dataset.put("ddsdd", null)

        ref.addValueEventListener(object: ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                dataset = mutableMapOf()
                for (budget in snapshot.children) {
                    dataset[budget.key] = budget.getValue<Budget>()
                }
                Log.i("BUDGETEER", "done")
                Log.i("BUDGETEER", dataset.toString())

//                val budgetList: RecyclerView = findViewById(R.id.budgetList)
//                budgetList.adapter?.notifyDataSetChanged()
                    budgetListAdapterSetup()
            }

            override fun onCancelled(error: DatabaseError) {
                Log.w("BUDGETEER", "loadPost:onCancelled", error.toException())
                snacky("error")
            }

        })

//        budgetListAdapterSetup()


    }

    override fun onStart() {
        super.onStart()

        findViewById<Button>(R.id.logout_button).setOnClickListener {
            logout()
        }
    }

    private fun budgetListAdapterSetup() {
        val adapter = BudgetListAdapter(dataset)

        val budgetList: RecyclerView = findViewById(R.id.budgetList)
        budgetList.layoutManager = GridLayoutManager(this, 2)
        budgetList.adapter = adapter
    }

    private fun logout() {
        auth.signOut()
        startActivity(Intent(applicationContext, LoginActivity::class.java))
    }

    private fun snacky(text: String) {
        val snack = Snackbar.make(findViewById(R.id.login_view), text, 5000)
        snack.show()
    }
}
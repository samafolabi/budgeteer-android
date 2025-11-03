package com.imperialmediallc.budgeteer

import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar

class ItemViewHolder(view: View) : RecyclerView.ViewHolder(view) {
    val label: TextView = view.findViewById(R.id.labelView)
    val income: EditText = view.findViewById(R.id.numberView)
    val edit: ImageButton = view.findViewById(R.id.editButton)

    init {
        edit.setOnClickListener {
                val snack = Snackbar.make(view, label.text, 3000)
                snack.show()
        }
    }
}
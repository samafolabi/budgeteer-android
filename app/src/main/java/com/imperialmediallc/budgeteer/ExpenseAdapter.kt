package com.imperialmediallc.budgeteer

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class ExpenseAdapter (private val expenses: MutableList<Any>?, private val labels: MutableList<String>?) :
    RecyclerView.Adapter<ItemViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.income_expense_item, parent, false)

        return ItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        holder.label.text = labels?.get(position) ?: ""
        holder.income.setText(expenses?.get(position).toString() ?: "0")
    }

    override fun getItemCount() = labels?.size ?: 0

}
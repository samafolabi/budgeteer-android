package com.imperialmediallc.budgeteer

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class IncomeAdapter (private val incomes: MutableList<Int>?, private val inlabels: MutableList<String>?) :
    RecyclerView.Adapter<ItemViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.income_expense_item, parent, false)

        return ItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        holder.label.text = inlabels?.get(position) ?: ""
        holder.income.setText(incomes?.get(position).toString() ?: "0")
    }

    override fun getItemCount() = inlabels?.size ?: 0
}
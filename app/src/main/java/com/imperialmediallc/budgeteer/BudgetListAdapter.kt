package com.imperialmediallc.budgeteer

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat.startActivity
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar

class BudgetListAdapter (private val dataSet: MutableMap<String?, Budget?>) :
    RecyclerView.Adapter<BudgetListAdapter.ViewHolder>() {

    class ViewHolder(view: View, context: Context) : RecyclerView.ViewHolder(view) {
        val textView: TextView = view.findViewById(R.id.budgetListTextView)
        var budget: Budget? = null

        init {
            textView.setOnClickListener {
                val text = textView.text.toString()

                context.startActivity(Intent(context.applicationContext, BudgetActivity::class.java)
                    .putExtra("budget", budget)
                    .putExtra("text", text))
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.budget_list_item, parent, false)

        return ViewHolder(view, parent.context)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val key = dataSet.keys.toList()[position]
        holder.textView.text = key
        holder.budget = dataSet[key]
    }

    override fun getItemCount() = dataSet.size
}
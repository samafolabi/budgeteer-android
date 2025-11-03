package com.imperialmediallc.budgeteer

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class BudgetActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        setContentView(R.layout.activity_budget)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }

        val data : Bundle? = getIntent().getExtras()
        val budget : Budget? = data?.getParcelable("budget");
        val text : String? = data?.getString("text");

        val title: TextView = findViewById(R.id.budget_title)
        title.setText(text)

        val incomeAdapter = IncomeAdapter(budget?.incomes, budget?.inlabels)
        val incomes: RecyclerView = findViewById(R.id.income)
        incomes.layoutManager = GridLayoutManager(this, 3)
        incomes.adapter = incomeAdapter

        val expenseAdapter = ExpenseAdapter(budget?.expenses, budget?.labels)
        val expenses: RecyclerView = findViewById(R.id.expenses)
        expenses.layoutManager = GridLayoutManager(this, 3)
        expenses.adapter = expenseAdapter
    }
}
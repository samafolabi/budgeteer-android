package com.imperialmediallc.budgeteer

import android.os.Parcelable
import com.google.firebase.database.IgnoreExtraProperties
import kotlinx.parcelize.Parcelize
import kotlinx.parcelize.RawValue

@Parcelize
@IgnoreExtraProperties
data class Budget(var expenses: @RawValue MutableList<Any>? = mutableListOf(),
                  var incomes: MutableList<Int>? = mutableListOf(),
                  var inlabels: MutableList<String>? = mutableListOf(),
                  var labels: MutableList<String>? = mutableListOf()) : Parcelable

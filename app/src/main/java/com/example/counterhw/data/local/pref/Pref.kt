package com.example.counterhw.data.local.pref

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.counterhw.core.AppKey

class Pref(context: Context) {
    private val pref: SharedPreferences = context.getSharedPreferences(AppKey.APP_KEY, Context.MODE_PRIVATE)

    fun saveCounter(counter: Int){
        pref.edit {
            putInt(AppKey.COUNTER_KEY, counter)
        }
    }

    fun getCounter(): Int{
        return pref.getInt(AppKey.COUNTER_KEY, 0)
    }

    fun saveIsReversed(isReversed: Boolean){
        pref.edit {
            putBoolean(AppKey.IS_REVERSED_KEY, isReversed)
        }
    }

    fun getIsReversed(): Boolean{
        return pref.getBoolean(AppKey.IS_REVERSED_KEY, false)
    }
}
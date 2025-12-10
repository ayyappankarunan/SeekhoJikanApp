package com.seekho.jikan.data.local.database

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class DatabaseConverters {
    
    private val gson = Gson()
    
    @TypeConverter
    fun fromStringList(value: List<String>?): String? {
        return value?.let { gson.toJson(it) }
    }
    
    @TypeConverter
    fun toStringList(value: String?): List<String>? {
        return value?.let {
            try {
                val listType = object : TypeToken<List<String>>() {}.type
                gson.fromJson(it, listType)
            } catch (e: Exception) {
                emptyList()
            }
        }
    }
}
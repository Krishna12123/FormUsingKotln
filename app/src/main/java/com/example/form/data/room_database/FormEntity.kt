package com.example.form.data.room_database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class FormEntity(
    @PrimaryKey(autoGenerate = true)
    val id : Int,
    val Name : String,
    val Age : Int

)

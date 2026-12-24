package com.example.form.data.room_database


import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
@Database(entities = [FormEntity::class], version = 1)
abstract class FormDatabase : RoomDatabase(){
    companion object{
        fun getInstance(context: Context): FormDatabase {
            return Room.databaseBuilder(
                context,
                FormDatabase::class.java,
                "app_database"

            ).build()
        }
    }

    abstract fun FormOperations() : FormOperation

}
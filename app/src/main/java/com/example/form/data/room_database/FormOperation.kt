package com.example.form.data.room_database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update


@Dao
interface FormOperation {
    @Insert
    suspend fun save(user: FormEntity)

    @Update
    suspend fun update(user : FormEntity)

    @Delete
    suspend fun Delete(user: FormEntity)

    @Query("Select * from FormEntity")
    suspend fun getAllUser(): List<FormEntity>

}
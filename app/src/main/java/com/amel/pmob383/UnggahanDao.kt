package com.amel.pmob383

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface UnggahanDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(unggahan: Unggahan)

    @Update
    fun update(unggahan: Unggahan)

    @Delete
    fun delete(unggahan: Unggahan)

    @Query("SELECT * FROM unggahan_table ORDER BY id DESC")
    fun getAllUnggahan(): LiveData<List<Unggahan>>

    @Query("SELECT * FROM unggahan_table WHERE id = :id")
    fun getUnggahanById(id: Int): LiveData<Unggahan>
}
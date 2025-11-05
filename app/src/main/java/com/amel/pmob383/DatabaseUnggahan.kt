package com.amel.pmob383

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Unggahan::class], version = 1, exportSchema = false)
abstract class DatabaseUnggahan : RoomDatabase() {

    abstract fun unggahanDao(): UnggahanDao

    companion object {
        @Volatile
        private var INSTANCE: DatabaseUnggahan? = null

        fun getDatabase(context: Context): DatabaseUnggahan {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DatabaseUnggahan::class.java,
                    "unggahan_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
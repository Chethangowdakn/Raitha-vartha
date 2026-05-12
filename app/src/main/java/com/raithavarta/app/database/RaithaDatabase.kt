package com.raithavarta.app.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [TipEntity::class], version = 1, exportSchema = false)
abstract class RaithaDatabase : RoomDatabase() {
    abstract fun tipDao(): TipDao
}

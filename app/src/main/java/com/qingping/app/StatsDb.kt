package com.qingping.app

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class StatsDb(context: Context) : SQLiteOpenHelper(context, "stats.db", null, 1) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE stats (package_name TEXT PRIMARY KEY, count INTEGER NOT NULL DEFAULT 0)")
    }
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}

    fun increment(pkg: String) {
        writableDatabase.execSQL(
            "INSERT INTO stats(package_name,count) VALUES(?,1) " +
            "ON CONFLICT(package_name) DO UPDATE SET count=count+1",
            arrayOf(pkg)
        )
    }

    fun getStats(): List<Pair<String, Int>> {
        val out = mutableListOf<Pair<String, Int>>()
        readableDatabase.rawQuery(
            "SELECT package_name,count FROM stats ORDER BY count DESC", null
        ).use { c ->
            while (c.moveToNext()) out += c.getString(0) to c.getInt(1)
        }
        return out
    }
}

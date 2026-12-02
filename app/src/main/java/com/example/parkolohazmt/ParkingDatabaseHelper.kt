package com.example.parkolohazmt

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ParkingDatabaseHelper(context: Context) : SQLiteOpenHelper(context, "parking.db", null, 2) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE parking (id INTEGER PRIMARY KEY AUTOINCREMENT, plate TEXT, arrival_time INTEGER, departure_time INTEGER, fee INTEGER)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS parking")
        onCreate(db)
    }

    fun addParking(plate: String, arrivalTime: Long) {
        val values = ContentValues().apply {
            put("plate", plate)
            put("arrival_time", arrivalTime)
            putNull("departure_time")
            putNull("fee")
        }
        writableDatabase.insert("parking", null, values)
    }

    fun getAllParkings(): List<Parking> {
        val cursor = readableDatabase.query(
            "parking", null, "departure_time IS NULL", null, null, null, "arrival_time ASC"
        )
        return readParkings(cursor)
    }

    fun getHistory(): List<Parking> {
        val cursor = readableDatabase.query(
            "parking", null, "departure_time IS NOT NULL", null, null, null, "departure_time DESC"
        )
        return readParkings(cursor)
    }

    fun isPlateParked(plate: String): Boolean {
        val cursor = readableDatabase.query(
            "parking", arrayOf("id"), "plate = ? AND departure_time IS NULL", arrayOf(plate),
            null, null, null
        )
        val exists = cursor.count > 0
        cursor.close()
        return exists
    }


    fun departParking(id: Int, departureTime: Long, fee: Int) {
        val values = ContentValues().apply {
            put("departure_time", departureTime)
            put("fee", fee)
        }
        writableDatabase.update("parking", values, "id = ?", arrayOf(id.toString()))
    }


    fun deleteHistory(id: Int) {
        writableDatabase.delete(
            "parking", "id = ? AND departure_time IS NOT NULL", arrayOf(id.toString())
        )
    }

    fun getTotalIncome(): Int {
        val cursor = readableDatabase.rawQuery(
            "SELECT SUM(fee) FROM parking WHERE departure_time IS NOT NULL", null
        )
        var total = 0
        if (cursor.moveToFirst() && !cursor.isNull(0)) {
            total = cursor.getInt(0)
        }
        cursor.close()
        return total
    }

    private fun readParkings(cursor: Cursor): List<Parking> {
        val parkings = mutableListOf<Parking>()
        with(cursor) {
            while (moveToNext()) {
                val id = getInt(getColumnIndexOrThrow("id"))
                val plate = getString(getColumnIndexOrThrow("plate"))
                val arrivalTime = getLong(getColumnIndexOrThrow("arrival_time"))
                val depIndex = getColumnIndexOrThrow("departure_time")
                val departureTime = if (isNull(depIndex)) null else getLong(depIndex)
                val feeIndex = getColumnIndexOrThrow("fee")
                val fee = if (isNull(feeIndex)) null else getInt(feeIndex)
                parkings.add(Parking(id, plate, arrivalTime, departureTime, fee))
            }
            close()
        }
        return parkings
    }

}
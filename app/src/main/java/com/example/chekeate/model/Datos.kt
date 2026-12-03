package com.example.chekeate.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "datos",
    indices = [Index(value = ["fecha"], unique = true)]
)
data class Datos(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    @ColumnInfo(name = "fecha")
    val fecha: String,
    @ColumnInfo(name = "sistolica")
    val sistolica: Int,
    @ColumnInfo(name = "diastolica")
    val diastolica: Int,
    @ColumnInfo(name = "oxigeno")
    val oxigeno: Int,
    @ColumnInfo(name = "glucosa")
    val glucosa: Int
)

package com.example.yellowtruckmanager.data.database

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION_1_2 = object : Migration(1, 2) {

    override fun migrate(db: SupportSQLiteDatabase) {

        db.execSQL(
            "ALTER TABLE equipo ADD COLUMN anio INTEGER NOT NULL DEFAULT 2026"
        )

        db.execSQL(
            "ALTER TABLE equipo ADD COLUMN kilometraje_actual INTEGER NOT NULL DEFAULT 0"
        )

        db.execSQL(
            "ALTER TABLE mantencion ADD COLUMN estado TEXT NOT NULL DEFAULT 'En proceso'"
        )
    }
}

val MIGRATION_2_3 = object : Migration(2, 3) {

    override fun migrate(db: SupportSQLiteDatabase) {

        db.execSQL(
            "ALTER TABLE producto_insumo ADD COLUMN codigo TEXT"
        )

        db.execSQL(
            "ALTER TABLE producto_insumo ADD COLUMN tipo TEXT NOT NULL DEFAULT 'Sin clasificar'"
        )

        db.execSQL(
            "CREATE UNIQUE INDEX IF NOT EXISTS index_producto_insumo_codigo ON producto_insumo(codigo)"
        )
    }
}

package com.example.yellowtruckmanager.data.database

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION_3_4 = object : Migration(3, 4) {

    override fun migrate(db: SupportSQLiteDatabase) {

        db.execSQL(
            "ALTER TABLE producto_insumo " +
                    "ADD COLUMN cantidad INTEGER NOT NULL DEFAULT 0"
        )
    }
}

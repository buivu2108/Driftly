package com.vtpmobile.driftly.core.data.database


import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.vtpmobile.driftly.core.data.model.AttendanceEntity
import com.vtpmobile.driftly.core.data.model.SubjectEntity

@Database(
    entities = [SubjectEntity::class, AttendanceEntity::class],
    version = 3,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class SubjectDatabase : RoomDatabase() {
    abstract fun subjectDao(): SubjectDao
    abstract fun attendanceDao(): AttendanceDao
}

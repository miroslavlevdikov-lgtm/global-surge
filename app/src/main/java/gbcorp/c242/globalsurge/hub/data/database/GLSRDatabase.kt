package gbcorp.c242.globalsurge.hub.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import gbcorp.c242.globalsurge.hub.data.dao.BookingDao
import gbcorp.c242.globalsurge.hub.data.database.converter.Converters
import gbcorp.c242.globalsurge.hub.data.entity.GLSRBookingEntity

@Database(
    entities = [GLSRBookingEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class GLSRDatabase : RoomDatabase() {

    abstract fun bookingDao(): BookingDao
}
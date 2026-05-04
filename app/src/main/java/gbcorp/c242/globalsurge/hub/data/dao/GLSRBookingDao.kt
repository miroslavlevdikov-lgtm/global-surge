package gbcorp.c242.globalsurge.hub.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import gbcorp.c242.globalsurge.hub.data.entity.GLSRBookingEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookingDao {

    @Query("SELECT * FROM bookings")
    fun observeAll(): Flow<List<GLSRBookingEntity>>

    @Query("SELECT * FROM bookings WHERE serviceId = :serviceId")
    fun observeByServiceId(serviceId: Int): Flow<GLSRBookingEntity?>

    @Query("SELECT * FROM bookings WHERE serviceId = :serviceId")
    suspend fun getByServiceId(serviceId: Int): GLSRBookingEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun save(bookingEntity: GLSRBookingEntity)

    @Query("DELETE FROM bookings WHERE booking_number = :bookingNumber")
    suspend fun deleteByBookingNumber(bookingNumber: String)
}
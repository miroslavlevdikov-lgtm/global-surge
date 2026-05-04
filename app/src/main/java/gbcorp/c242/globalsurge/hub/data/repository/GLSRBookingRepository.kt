package gbcorp.c242.globalsurge.hub.data.repository

import gbcorp.c242.globalsurge.hub.data.dao.BookingDao
import gbcorp.c242.globalsurge.hub.data.entity.GLSRBookingEntity
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class GLSRBookingRepository(
    private val bookingDao: BookingDao,
    private val coroutineDispatcher: CoroutineDispatcher,
) {
    fun observeAll(): Flow<List<GLSRBookingEntity>> {
        return bookingDao.observeAll()
    }

    suspend fun save(bookingEntity: GLSRBookingEntity) {
        return withContext(coroutineDispatcher) {
            bookingDao.save(bookingEntity)
        }
    }

    suspend fun deleteByBookingNumber(bookingNumber: String) {
        withContext(coroutineDispatcher) {
            bookingDao.deleteByBookingNumber(bookingNumber)
        }
    }
}
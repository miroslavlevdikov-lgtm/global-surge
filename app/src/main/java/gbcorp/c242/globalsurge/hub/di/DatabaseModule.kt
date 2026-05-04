package gbcorp.c242.globalsurge.hub.di

import androidx.room.Room
import gbcorp.c242.globalsurge.hub.data.database.GLSRDatabase
import org.koin.dsl.module

private const val DB_NAME = "glsr_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = GLSRDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<GLSRDatabase>().bookingDao() }
}
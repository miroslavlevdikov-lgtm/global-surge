package gbcorp.c242.globalsurge.hub

import android.app.Application
import gbcorp.c242.globalsurge.hub.di.dataModule
import gbcorp.c242.globalsurge.hub.di.dispatcherModule
import gbcorp.c242.globalsurge.hub.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class GLSRApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@GLSRApplication)
            modules(appModules)
        }
    }
}
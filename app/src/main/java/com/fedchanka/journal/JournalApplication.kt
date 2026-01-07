package com.fedchanka.journal

import android.app.Application
import com.fedchanka.journal.di.koinModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class JournalApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@JournalApplication)
            modules(koinModule)
        }
    }
}

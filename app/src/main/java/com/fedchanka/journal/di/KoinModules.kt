package com.fedchanka.journal.di

import com.fedchanka.journal.domain.FileRepository
import com.fedchanka.journal.data.FileRepositoryImpl
import com.fedchanka.journal.domain.RecordRepository
import com.fedchanka.journal.data.RecordRepositoryImpl
import com.fedchanka.journal.presentation.recording.RecordingViewModel
import org.koin.android.ext.koin.androidApplication
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val koinModule: Module
    get() = module {
        single<FileRepository> {
            FileRepositoryImpl(
                recordingsDirectory = androidApplication().filesDir
            )
        }
        single<RecordRepository>{
            RecordRepositoryImpl(androidContext())
        }
        viewModelOf(::RecordingViewModel)
    }

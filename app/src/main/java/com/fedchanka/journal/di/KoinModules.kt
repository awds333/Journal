package com.fedchanka.journal.di

import app.cash.sqldelight.adapter.primitive.IntColumnAdapter
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.fedchanka.journal.JournalDB
import com.fedchanka.journal.Record
import com.fedchanka.journal.domain.FileRepository
import com.fedchanka.journal.data.FileRepositoryImpl
import com.fedchanka.journal.domain.RecordRepository
import com.fedchanka.journal.data.RecordRepositoryImpl
import com.fedchanka.journal.domain.RecordMetadataRetriever
import com.fedchanka.journal.domain.usecase.DeleteRecordUseCase
import com.fedchanka.journal.domain.usecase.SaveRecordUseCase
import com.fedchanka.journal.presentation.catalog.CatalogViewModel
import com.fedchanka.journal.presentation.recording.RecordingViewModel
import org.koin.android.ext.koin.androidApplication
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val koinModule: Module
    get() = module {
        viewModelOf(::RecordingViewModel)
        viewModelOf(::CatalogViewModel)

        factoryOf(::DeleteRecordUseCase)
        factoryOf(::SaveRecordUseCase)

        single {
            RecordMetadataRetriever(androidContext())
        }

        single<FileRepository> {
            FileRepositoryImpl(
                recordingsDirectory = androidApplication().filesDir
            )
        }

        single<RecordRepository> {
            RecordRepositoryImpl(get())
        }

        single {
            val driver = AndroidSqliteDriver(JournalDB.Schema, androidContext(), "journal.db")
            JournalDB(
                driver = driver,
                recordAdapter = Record.Adapter(
                    widthAdapter = IntColumnAdapter,
                    heightAdapter = IntColumnAdapter
                )
            )
        }

        single {
            get<JournalDB>().recordQueries
        }
    }

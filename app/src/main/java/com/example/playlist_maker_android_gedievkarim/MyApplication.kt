package com.example.playlist_maker_android_gedievkarim

import android.app.Application
import com.example.playlist_maker_android_gedievkarim.data.di.repositoryModule
import com.example.playlist_maker_android_gedievkarim.ui.view_model.SearchViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.context.GlobalContext.startKoin
import org.koin.dsl.module

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            val viewModelModule = module {
                viewModel {
                    SearchViewModel(get())
                }
            }
            modules(repositoryModule, viewModelModule)
        }
    }
}
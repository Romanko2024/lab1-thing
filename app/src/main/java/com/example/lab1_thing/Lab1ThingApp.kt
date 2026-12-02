package com.example.lab1_thing

import android.app.Application
import com.example.lab1_thing.api.AppKtorApi
import com.example.lab1_thing.api.AppKtorClient
import com.example.lab1_thing.db.AppDataBase
import com.example.lab1_thing.repository.AppRepository
import com.example.lab1_thing.repository.AppRepositoryImpl

class Lab1ThingApp : Application() {

    private val appDataBase by lazy { AppDataBase.getDatabase(this) }
    private val appKtorApi by lazy { AppKtorApi(AppKtorClient.instance) }

    val appRepository: AppRepository by lazy {
        AppRepositoryImpl(
            appDao = appDataBase.appDao(),
            appKtorApi = appKtorApi
        )
    }
}
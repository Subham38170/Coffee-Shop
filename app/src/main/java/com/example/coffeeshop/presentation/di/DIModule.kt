package com.example.coffeeshop.presentation.di

import com.google.firebase.Firebase
import com.google.firebase.database.FirebaseDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DIModule {



    @Provides
    @Singleton
    fun provideDatabase(): FirebaseDatabase{
        return FirebaseDatabase.getInstance()
    }

}
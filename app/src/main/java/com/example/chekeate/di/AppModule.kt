package com.example.chekeate.di

import android.content.Context
import androidx.room.Room
import com.example.chekeate.datastore.StoreOnBoarding
import com.example.chekeate.room.DatosDatabase
import com.example.chekeate.room.DatosDatabaseDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun providesDatosDao(datosDatabase: DatosDatabase): DatosDatabaseDao {
        return datosDatabase.datosDao()
    }

    @Singleton
    @Provides
    fun providesDatosDatabase(@ApplicationContext context: Context): DatosDatabase {
        return Room.databaseBuilder(
            context,
            DatosDatabase::class.java,
            "chekeate_db"
        ).fallbackToDestructiveMigration(dropAllTables = true)
            .build()
    }

    @Singleton
    @Provides
    fun providesStoreOnBoarding(@ApplicationContext context: Context): StoreOnBoarding {
        return StoreOnBoarding(context)
    }
}

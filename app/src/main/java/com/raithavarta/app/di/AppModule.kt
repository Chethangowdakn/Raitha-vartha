package com.raithavarta.app.di

import android.content.Context
import android.content.SharedPreferences
import androidx.room.Room
import com.raithavarta.app.data.ApiService
import com.raithavarta.app.database.RaithaDatabase
import com.raithavarta.app.database.TipDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): RaithaDatabase =
        Room.databaseBuilder(context, RaithaDatabase::class.java, "raitha_varta.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideTipDao(database: RaithaDatabase): TipDao = database.tipDao()

    @Provides
    @Singleton
    fun providePreferences(@ApplicationContext context: Context): SharedPreferences =
        context.getSharedPreferences("raitha_settings", Context.MODE_PRIVATE)

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        val logger = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BASIC }
        val client = OkHttpClient.Builder().addInterceptor(logger).build()
        return Retrofit.Builder()
            .baseUrl("https://example.com/api/")
            .client(client)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
    }

    @Provides
    fun provideApiService(retrofit: Retrofit): ApiService = retrofit.create(ApiService::class.java)
}

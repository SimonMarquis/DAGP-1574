package com.example.lib

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent


@Module
@InstallIn(SingletonComponent::class)
internal class LibModule {
    @Provides
    fun providesLib(): Lib = Lib()
}

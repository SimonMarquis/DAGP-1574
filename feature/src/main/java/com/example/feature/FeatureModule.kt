package com.example.feature

import com.example.lib.Lib
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent


@Module
@InstallIn(SingletonComponent::class)
internal class FeatureModule {
    @Provides
    fun providesFeature(lib: Lib): Feature = Feature()
}

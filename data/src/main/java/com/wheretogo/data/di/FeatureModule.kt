package com.wheretogo.data.di

import android.content.Context
import coil.ImageLoader
import com.wheretogo.data.feature.StoragePathMapper
import com.wheretogo.data.feature.StorageReferenceFetcher
import com.wheretogo.data.model.confg.ImageConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object FeatureModule {

    @Provides
    @Singleton
    fun provideImageLoader(
        @ApplicationContext context: Context,
        imageConfig: ImageConfig
    ): ImageLoader =
        ImageLoader.Builder(context)
            .components {
                add(StoragePathMapper())
                add(StorageReferenceFetcher.Factory(imageConfig))
            }.build()
}
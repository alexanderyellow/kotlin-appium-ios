package com.planner5d.config

import io.smallrye.config.SmallRyeConfigBuilder

object ConfigManager {
    val config: AppConfig

    init {
        val smallRyeConfig = SmallRyeConfigBuilder()
            .addDefaultSources()
            .addDiscoveredSources()
            .addDefaultInterceptors()
            .withMapping(AppConfig::class.java)
            .build()

        this.config = smallRyeConfig.getConfigMapping<AppConfig>(AppConfig::class.java)
    }
}
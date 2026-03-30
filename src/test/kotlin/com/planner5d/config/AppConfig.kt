package com.planner5d.config

import io.smallrye.config.ConfigMapping

@ConfigMapping(prefix = "")
interface AppConfig {
    fun appiumServerUrl(): String
    fun appPath(): String
    fun deviceName(): String
    fun platformVersion(): String
    fun screenshotsDir(): String
}

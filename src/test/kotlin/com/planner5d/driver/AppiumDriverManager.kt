package com.planner5d.driver

import com.planner5d.config.AppConfig
import com.planner5d.config.ConfigManager
import io.appium.java_client.ios.IOSDriver
import io.appium.java_client.ios.options.XCUITestOptions
import java.io.File
import java.net.URI
import java.nio.file.Paths
import java.time.Duration

/**
 * Creates and configures an [IOSDriver] instance with XCUITest options.
 */
class AppiumDriverManager {

    private val timeout = Duration.ofSeconds(60)
    private val config: AppConfig = ConfigManager.config
    private lateinit var driver: IOSDriver

    fun createDriver(): IOSDriver {
        val options = XCUITestOptions()
            .setApp(resolveAppPath(config.appPath()))
            .setDeviceName(config.deviceName())
            .setPlatformVersion(config.platformVersion())
            .setNoReset(false)
            .setNewCommandTimeout(timeout)
            .setWdaLaunchTimeout(timeout)
            .setWdaConnectionTimeout(timeout)

        return IOSDriver(URI.create(config.appiumServerUrl()).toURL(), options).also { driver = it }
    }

    private fun resolveAppPath(configPath: String): String {
        if (File(configPath).isAbsolute) return configPath

        val resourceName = File(configPath).name
        val resourceUrl = Thread.currentThread().contextClassLoader.getResource(resourceName)
        if (resourceUrl != null) {
            return Paths.get(resourceUrl.toURI()).toString()
        }

        return File(configPath).absolutePath
    }
}

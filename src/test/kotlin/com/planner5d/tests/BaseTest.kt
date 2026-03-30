package com.planner5d.tests

import com.planner5d.driver.AppiumDriverManager
import com.planner5d.tests.extensions.ScreenshotExtension
import io.appium.java_client.ios.IOSDriver
import org.junit.jupiter.api.AfterAll
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Timeout
import org.junit.jupiter.api.extension.RegisterExtension
import java.util.concurrent.TimeUnit

@Timeout(value = 30, unit = TimeUnit.SECONDS)
abstract class BaseTest {

    protected lateinit var driver: IOSDriver
    private val driverManager = AppiumDriverManager()

    @RegisterExtension
    val screenshotExtension = ScreenshotExtension()

    @BeforeEach
    fun globalSetUp() {
        driver = driverManager.createDriver()
        screenshotExtension.setDriver(driver)
    }

    @AfterEach
    fun globalTearDown() {
        if (::driver.isInitialized) {
            driver.quit()
        }
    }
}

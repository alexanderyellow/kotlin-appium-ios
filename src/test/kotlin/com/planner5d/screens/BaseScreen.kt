package com.planner5d.screens

import com.planner5d.elements.AppiumElement
import com.planner5d.utils.getLogger
import io.appium.java_client.AppiumDriver
import org.openqa.selenium.TimeoutException

abstract class BaseScreen {
    private val log = getLogger()
    
    abstract val driver: AppiumDriver
    protected abstract val screenIdentifier: AppiumElement

    fun assertScreenIsOpened() {
        log.info("Verifying if screen is opened...")
        try {
            screenIdentifier.waitForReadyState()
        } catch (e: TimeoutException) {
            log.error("Failed to open screen. Element not found in time.", e)
            throw AssertionError("Screen with identifier '$screenIdentifier' isn't opened", e)
        }
    }
}

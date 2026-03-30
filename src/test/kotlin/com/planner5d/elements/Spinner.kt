package com.planner5d.elements

import com.planner5d.utils.getLogger
import io.appium.java_client.AppiumDriver
import org.openqa.selenium.By
import org.openqa.selenium.support.ui.ExpectedConditions

class Spinner(drv: AppiumDriver, loc: By) : AppiumElement(drv, loc) {
    private val log = getLogger()

    override fun waitForReadyState() {
        log.info("Skipping waitForReadyState for Spinner: {}", locator)
    }

    fun waitForDisappear() {
        log.info("Waiting for Spinner to disappear: {}", locator)
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator))
    }
}

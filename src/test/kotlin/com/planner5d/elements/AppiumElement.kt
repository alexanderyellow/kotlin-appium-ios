package com.planner5d.elements

import com.planner5d.utils.getLogger
import io.appium.java_client.AppiumDriver
import org.openqa.selenium.By
import org.openqa.selenium.NoSuchElementException
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.FluentWait
import java.time.Duration

/**
 * Abstract base class for Appium UI elements with built-in fluent wait logic.
 */
abstract class AppiumElement(
    private val driver: AppiumDriver,
    protected val locator: By,
    timeout: Long = 10
) {
    private val log = getLogger()

    protected val wait: FluentWait<AppiumDriver> = FluentWait(driver)
        .withTimeout(Duration.ofSeconds(timeout))
        .pollingEvery(Duration.ofMillis(250))
        .ignoring(NoSuchElementException::class.java)

    protected val element: WebElement
        get() = driver.findElement(locator)

    open fun waitForReadyState() {
        log.debug("Waiting for element to be visible: {}", locator)
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator))
    }

    override fun toString(): String = locator.toString()
}

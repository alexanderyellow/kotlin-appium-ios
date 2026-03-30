package com.planner5d.elements

import com.planner5d.utils.getLogger
import io.appium.java_client.AppiumDriver
import org.openqa.selenium.By
import kotlin.reflect.KProperty

/**
 * Thread-safe property delegate that lazily creates and caches an [AppiumElement] instance.
 */
class UIElement<T : AppiumElement>(
    private val driver: AppiumDriver,
    private val locator: By,
    private val factory: (AppiumDriver, By) -> T
) {
    private val log = getLogger()
    
    @Volatile
    private var cachedElement: T? = null

    operator fun getValue(thisRef: Any?, property: KProperty<*>): T {
        log.debug("Getting element: {}", locator)
        val element = cachedElement ?: synchronized(this) {
            cachedElement ?: factory(driver, locator).also { cachedElement = it }
        }

        element.waitForReadyState()

        return element
    }
}

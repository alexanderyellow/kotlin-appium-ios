package com.planner5d.elements

import io.appium.java_client.AppiumDriver
import org.openqa.selenium.By

class Button(drv: AppiumDriver, loc: By) : AppiumElement(drv, loc) {
    fun click() = element.click()
    fun title(): String = element.text
    fun isVisible(): Boolean = element.isDisplayed
}

package com.planner5d.elements

import io.appium.java_client.AppiumDriver
import org.openqa.selenium.By

class Text(drv: AppiumDriver, loc: By) : AppiumElement(drv, loc) {
    fun read(): String = element.text
}

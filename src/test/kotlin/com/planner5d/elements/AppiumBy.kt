package com.planner5d.elements

import io.appium.java_client.AppiumDriver
import org.openqa.selenium.By

fun AppiumDriver.button(locator: By) = UIElement(this, locator) { drv, loc -> Button(drv, loc) }
fun AppiumDriver.text(locator: By) = UIElement(this, locator) { drv, loc -> Text(drv, loc) }
fun AppiumDriver.spinner(locator: By) = UIElement(this, locator) { drv, loc -> Spinner(drv, loc) }

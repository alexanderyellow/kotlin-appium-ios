package com.planner5d.screens

import com.planner5d.elements.spinner
import com.planner5d.elements.text
import io.appium.java_client.AppiumBy
import io.appium.java_client.ios.IOSDriver
import io.qameta.allure.Step

class SplashScreen(override val driver: IOSDriver) : BaseScreen() {

    override val screenIdentifier by driver.text(AppiumBy.accessibilityId("splash_screen_title"))
    private val loadingSpinner by driver.spinner(AppiumBy.accessibilityId("spinner"))

    @Step("Wait for app to fully load")
    fun waitForAppToLoad() {
        loadingSpinner.waitForDisappear()
    }
}

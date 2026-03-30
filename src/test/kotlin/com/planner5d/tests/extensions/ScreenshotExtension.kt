package com.planner5d.tests.extensions

import com.planner5d.config.ConfigManager
import com.planner5d.utils.attachToAllure
import com.planner5d.utils.saveScreenshot
import io.appium.java_client.ios.IOSDriver
import org.junit.jupiter.api.extension.AfterTestExecutionCallback
import org.junit.jupiter.api.extension.ExtensionContext

class ScreenshotExtension : AfterTestExecutionCallback {

    private var driver: IOSDriver? = null

    fun setDriver(driver: IOSDriver) {
        this.driver = driver
    }

    private fun screenshotPath(methodName: String) =
        "${ConfigManager.config.screenshotsDir()}/${methodName}_${System.currentTimeMillis()}.png"

    private fun takeAndSaveScreenshot(methodName: String) {
        driver?.let {
            saveScreenshot(it, screenshotPath(methodName))
            attachToAllure(it, "Exported Screenshot – ${screenshotPath(methodName)}")
        }
    }

    override fun afterTestExecution(context: ExtensionContext) {
        takeAndSaveScreenshot(context.testMethod.get().name)
    }
}
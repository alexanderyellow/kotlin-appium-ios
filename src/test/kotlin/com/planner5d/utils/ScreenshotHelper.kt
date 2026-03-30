package com.planner5d.utils

import io.appium.java_client.ios.IOSDriver
import io.qameta.allure.Allure
import org.openqa.selenium.OutputType
import java.io.ByteArrayInputStream
import java.io.File


fun takeScreenshotBytes(driver: IOSDriver): ByteArray =
    driver.getScreenshotAs(OutputType.BYTES)

fun saveScreenshot(driver: IOSDriver, filePath: String) {
    val bytes = takeScreenshotBytes(driver)
    File(filePath).apply { parentFile?.mkdirs() }.writeBytes(bytes)
}

fun attachToAllure(driver: IOSDriver, name: String = "Screenshot") {
    val bytes = takeScreenshotBytes(driver)
    Allure.addAttachment(name, "image/png", ByteArrayInputStream(bytes), "png")
}

package com.planner5d.screens

import com.planner5d.elements.button
import com.planner5d.elements.text
import io.appium.java_client.AppiumBy
import io.appium.java_client.ios.IOSDriver
import io.qameta.allure.Step
import org.assertj.core.api.Assertions.assertThat

class MainScreen(override val driver: IOSDriver) : BaseScreen() {

    override val screenIdentifier by driver.text(AppiumBy.accessibilityId("localized_message"))
    private val languageNameText by driver.text(AppiumBy.accessibilityId("language_name"))
    private val clickOnMeButton by driver.button(AppiumBy.accessibilityId("click_on_me_button"))

    @Step("Press 'Click on me' button")
    fun clickButton() = clickOnMeButton.click()

    @Step("Get language name")
    fun getLanguageName(): String = languageNameText.read()

    @Step("Assert button is visible and has title '{title}'")
    fun assertButton(title: String) {
        assertThat(clickOnMeButton.isVisible()).isTrue
        assertThat(clickOnMeButton.title()).isEqualTo(title)
    }

    @Step("Assert message is equal to '{expectedLanguageName}'")
    fun assertMessage(expectedLanguageName: String?) {
        val actualLanguageName = screenIdentifier.read()
        assertThat(actualLanguageName).isEqualTo(expectedLanguageName)
    }
}

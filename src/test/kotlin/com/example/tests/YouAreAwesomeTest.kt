package com.example.tests

import com.example.objects.Language
import com.example.screens.MainScreen
import com.example.screens.SplashScreen
import com.example.utils.valueOfOrNull
import io.qameta.allure.Feature
import io.qameta.allure.Story
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

@Feature("You Are Awesome App")
@Story("Button interaction and message change")
class YouAreAwesomeTest : BaseTest() {

    companion object {
        private const val BUTTON_TITLE = "Click on me"
    }

    @BeforeEach
    fun launchApp() {
        SplashScreen(driver).waitForAppToLoad()
    }

    @Test
    fun testButtonPressChangesMessage() {
        MainScreen(driver).run {
            repeat(Language.entries.size) {
                val languageName = valueOfOrNull<Language>(getLanguageName().uppercase())?.languageName
                assertButton(BUTTON_TITLE)
                assertMessage(languageName)
                clickButton()
            }

            assertScreenIsOpened()
        }
    }
}

package com.planner5d.tests

import com.planner5d.objects.Language
import com.planner5d.screens.MainScreen
import com.planner5d.screens.SplashScreen
import com.planner5d.utils.valueOfOrNull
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

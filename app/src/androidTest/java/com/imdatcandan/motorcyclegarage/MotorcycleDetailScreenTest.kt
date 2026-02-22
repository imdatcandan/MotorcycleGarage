package com.imdatcandan.motorcyclegarage

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.platform.app.InstrumentationRegistry
import com.imdatcandan.motorcyclegarage.domain.model.Motorcycle
import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleType
import com.imdatcandan.motorcyclegarage.domain.repository.MotorcycleRepository
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import java.util.Calendar
import javax.inject.Inject

@HiltAndroidTest
class MotorcycleDetailScreenTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Inject
    lateinit var repository: MotorcycleRepository

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Before
    fun setUp() {
        hiltRule.inject()
        runBlocking {
            // Add a test bike and another from the same manufacturer
            repository.insertMotorcycle(
                Motorcycle(
                    id = 1,
                    manufacturer = "BMW",
                    model = "R1250GS",
                    power = 136,
                    type = MotorcycleType.ADVENTURE,
                    yearOfConstruction = 2022
                )
            )
            repository.insertMotorcycle(
                Motorcycle(
                    id = 2,
                    manufacturer = "BMW",
                    model = "S1000RR",
                    power = 205,
                    type = MotorcycleType.SPORT,
                    yearOfConstruction = 2023
                )
            )
        }
    }

    @Test
    fun detailScreen_displaysCorrectInfo_andAge() {
        // 1. Navigate to Detail Screen
        composeTestRule.onNodeWithText("BMW R1250GS").performClick()

        // 2. Verify basic info
        composeTestRule.onNodeWithText("BMW R1250GS").assertIsDisplayed()
        composeTestRule.onNodeWithText("136 HP").assertIsDisplayed()
        composeTestRule.onNodeWithText("Adventure").assertIsDisplayed()
        composeTestRule.onNodeWithText("2022").assertIsDisplayed()

        // 3. Verify age calculation
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        val expectedAge = currentYear - 2022
        composeTestRule.onNodeWithText(context.getString(R.string.label_age, expectedAge)).assertIsDisplayed()

        // 4. Verify "More from BMW" section
        composeTestRule.onNodeWithText(context.getString(R.string.section_more_from, "BMW")).assertIsDisplayed()
        composeTestRule.onNodeWithText("S1000RR").assertIsDisplayed()
    }

    @Test
    fun detailScreen_deleteMotorcycle_navigatesToDashboard() {
        // 1. Navigate to Detail Screen
        composeTestRule.onNodeWithText("BMW R1250GS").performClick()

        // 2. Click Delete in the top bar
        val deleteDescription = context.getString(R.string.btn_delete)
        composeTestRule.onNodeWithContentDescription(deleteDescription).performClick()

        // 3. Verify we are back on Dashboard and the bike is gone
        composeTestRule.onNodeWithText(context.getString(R.string.dashboard_title)).assertIsDisplayed()
        composeTestRule.onNodeWithText("BMW R1250GS").assertDoesNotExist()
    }
}

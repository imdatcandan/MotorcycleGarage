package com.imdatcandan.motorcyclegarage

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.platform.app.InstrumentationRegistry
import com.imdatcandan.motorcyclegarage.domain.model.Motorcycle
import com.imdatcandan.motorcyclegarage.domain.model.MotorcycleType
import com.imdatcandan.motorcyclegarage.domain.repository.MotorcycleRepository
import com.imdatcandan.motorcyclegarage.ui.detail.MotorcycleDetailScreen
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import java.util.Calendar
import javax.inject.Inject

@HiltAndroidTest
class MotorcycleDetailTest {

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
            repository.insertMotorcycle(
                Motorcycle(
                    manufacturer = "Honda",
                    model = "Goldwing",
                    power = 125,
                    type = MotorcycleType.CRUISER,
                    yearOfConstruction = 2020
                )
            )
            repository.insertMotorcycle(
                Motorcycle(
                    manufacturer = "Honda",
                    model = "Rebel",
                    power = 45,
                    type = MotorcycleType.CRUISER,
                    yearOfConstruction = 2022
                )
            )
        }
    }

    @Test
    fun detailScreen_displaysCorrectInfo() {
        // 1. Navigate to Detail Screen
        composeTestRule.onNodeWithText("Honda Goldwing").performClick()

        // 2. Verify info
        composeTestRule.onNodeWithText("Honda Goldwing").assertIsDisplayed()
        
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        val expectedAge = currentYear - 2020
        composeTestRule.onNodeWithText(context.getString(R.string.label_age, expectedAge)).assertIsDisplayed()
        
        composeTestRule.onNodeWithText("125 HP").assertIsDisplayed()
        composeTestRule.onNodeWithText("2020").assertIsDisplayed()
        
        // 3. Verify "More from Honda" section
        composeTestRule.onNodeWithText(context.getString(R.string.section_more_from, "Honda")).assertIsDisplayed()
        composeTestRule.onNodeWithText("Rebel").assertIsDisplayed()
    }
}

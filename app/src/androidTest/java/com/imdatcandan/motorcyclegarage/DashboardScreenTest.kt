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
import javax.inject.Inject

@HiltAndroidTest
class DashboardScreenTest {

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
    }

    @Test
    fun dashboard_showsEmptyState_whenNoMotorcycles() {
        val emptyMessage = context.getString(R.string.no_motorcycles_message)
        composeTestRule.onNodeWithText(emptyMessage).assertIsDisplayed()
    }

    @Test
    fun dashboard_hasAddFab() {
        val addDescription = context.getString(R.string.add_motorcycle_content_description)
        composeTestRule.onNodeWithContentDescription(addDescription).assertIsDisplayed()
    }

    @Test
    fun dashboard_displaysMotorcycleList() {
        val bike = Motorcycle(manufacturer = "Ducati", model = "Monster", power = 111, type = MotorcycleType.SPORT, yearOfConstruction = 2021)
        runBlocking { repository.insertMotorcycle(bike) }

        composeTestRule.onNodeWithText("Ducati Monster").assertIsDisplayed()
    }


    @Test
    fun dashboard_addFab_navigatesToAddScreen() {
        val addDescription = context.getString(R.string.add_motorcycle_content_description)
        composeTestRule.onNodeWithContentDescription(addDescription).performClick()

        composeTestRule.onNodeWithText(context.getString(R.string.add_motorcycle_title)).assertIsDisplayed()
    }
}

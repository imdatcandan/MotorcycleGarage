package com.imdatcandan.motorcyclegarage

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.platform.app.InstrumentationRegistry
import com.imdatcandan.motorcyclegarage.ui.navigation.Screen
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@HiltAndroidTest
class AddMotorcycleScreenTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Before
    fun setUp() {
        hiltRule.inject()
        // Navigate to Add screen
        composeTestRule.onNodeWithContentDescription(context.getString(R.string.add_motorcycle_content_description)).performClick()
    }

    @Test
    fun addMotorcycle_showsError_whenFieldsAreEmpty() {
        composeTestRule.onNodeWithContentDescription(context.getString(R.string.btn_save)).performClick()
        composeTestRule.onNodeWithText(context.getString(R.string.error_fill_all_fields)).assertIsDisplayed()
    }

    @Test
    fun addMotorcycle_navigatesBack_onSuccess() {
        composeTestRule.onNodeWithText(context.getString(R.string.label_manufacturer)).performTextInput("Yamaha")
        composeTestRule.onNodeWithText(context.getString(R.string.label_model)).performTextInput("MT-07")
        composeTestRule.onNodeWithText(context.getString(R.string.label_power)).performTextInput("73")
        
        // Select Type
        composeTestRule.onNodeWithText(context.getString(R.string.label_type)).performClick()
        composeTestRule.onNodeWithText(context.getString(R.string.type_sport)).performClick()

        // Select Year
        composeTestRule.onNodeWithText(context.getString(R.string.label_year)).performClick()
        composeTestRule.onNodeWithText("2023").performClick()

        composeTestRule.onNodeWithContentDescription(context.getString(R.string.btn_save)).performClick()

        // Verify back on Dashboard
        composeTestRule.onNodeWithText(context.getString(R.string.dashboard_title)).assertIsDisplayed()
        composeTestRule.onNodeWithText("Yamaha MT-07").assertIsDisplayed()
    }
}

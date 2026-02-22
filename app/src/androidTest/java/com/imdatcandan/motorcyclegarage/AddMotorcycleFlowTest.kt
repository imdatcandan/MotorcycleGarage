package com.imdatcandan.motorcyclegarage

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.platform.app.InstrumentationRegistry
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@HiltAndroidTest
class AddMotorcycleFlowTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    @Test
    fun addMotorcycle_flow_success() {
        // 1. Click FAB to go to Add Screen
        val addDescription = context.getString(R.string.add_motorcycle_content_description)
        composeTestRule.onNodeWithContentDescription(addDescription).performClick()

        // 2. Fill in details
        composeTestRule.onNodeWithText(context.getString(R.string.label_manufacturer)).performTextInput("Kawasaki")
        composeTestRule.onNodeWithText(context.getString(R.string.label_model)).performTextInput("Z900")
        composeTestRule.onNodeWithText(context.getString(R.string.label_power)).performTextInput("125")
        
        // Select Type (it's a dropdown)
        composeTestRule.onNodeWithText(context.getString(R.string.label_type)).performClick()
        composeTestRule.onNodeWithText(context.getString(R.string.type_sport)).performClick()

        // Select Year (it's a dropdown)
        composeTestRule.onNodeWithText(context.getString(R.string.label_year)).performClick()
        composeTestRule.onNodeWithText("2024").performClick()

        // 3. Click Save
        val saveDescription = context.getString(R.string.btn_save)
        composeTestRule.onNodeWithContentDescription(saveDescription).performClick()

        // 4. Verify back on Dashboard and item is present
        composeTestRule.onNodeWithText("Kawasaki Z900").assertIsDisplayed()
    }
}

package com.awesomeapp.cartcheckout

import org.junit.Test
import org.junit.Before
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import org.junit.Rule
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.ExperimentalCoroutinesApi
import org.junit.Assert.*
import kotlin.test.assertTrue
import kotlin.test.assertNotNull
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import com.awesomeapp.cartcheckout.*


@OptIn(ExperimentalCoroutinesApi::class)
class State202_10Test {
        @Test
    fun `test loading state`() {
        val state = State202_10.Loading
        assertNotNull(state)
    }

    @Test
    fun `test success state`() {
        val state = State202_10.Success("test data")
        assertNotNull(state)
        assertEquals("test data", (state as State202_10.Success).data)
    }

    @Test
    fun `test error state`() {
        val state = State202_10.Error("test error")
        assertNotNull(state)
        assertEquals("test error", (state as State202_10.Error).message)
    }
}

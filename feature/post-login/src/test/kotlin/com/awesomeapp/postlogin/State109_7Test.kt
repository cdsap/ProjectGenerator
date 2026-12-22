package com.awesomeapp.postlogin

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
import com.awesomeapp.postlogin.*


@OptIn(ExperimentalCoroutinesApi::class)
class State109_7Test {
        @Test
    fun `test loading state`() {
        val state = State109_7.Loading
        assertNotNull(state)
    }

    @Test
    fun `test success state`() {
        val state = State109_7.Success("test data")
        assertNotNull(state)
        assertEquals("test data", (state as State109_7.Success).data)
    }

    @Test
    fun `test error state`() {
        val state = State109_7.Error("test error")
        assertNotNull(state)
        assertEquals("test error", (state as State109_7.Error).message)
    }
}

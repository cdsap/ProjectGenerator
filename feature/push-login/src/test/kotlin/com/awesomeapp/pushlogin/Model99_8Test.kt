package com.awesomeapp.pushlogin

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
import com.awesomeapp.pushlogin.*


@OptIn(ExperimentalCoroutinesApi::class)
class Model99_8Test {
        @Test
    fun `test model creation`() {
        val model = Model99_8()
        assertNotNull(model)
    }
}

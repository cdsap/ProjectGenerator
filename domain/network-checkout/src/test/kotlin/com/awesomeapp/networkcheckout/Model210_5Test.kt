package com.awesomeapp.networkcheckout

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
import com.awesomeapp.networkcheckout.*


@OptIn(ExperimentalCoroutinesApi::class)
class Model210_5Test {
        @Test
    fun `test model creation`() {
        val model = Model210_5()
        assertNotNull(model)
    }
}

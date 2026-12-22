package com.awesomeapp.calendar

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository29_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository29_2 Repository"
    }
}

package com.awesomeapp.calendarlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository127_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository127_2 Repository"
    }
}

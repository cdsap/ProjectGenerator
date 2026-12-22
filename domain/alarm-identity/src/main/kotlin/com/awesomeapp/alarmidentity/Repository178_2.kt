package com.awesomeapp.alarmidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository178_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository178_2 Repository"
    }
}

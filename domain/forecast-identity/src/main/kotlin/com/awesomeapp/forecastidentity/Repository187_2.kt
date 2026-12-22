package com.awesomeapp.forecastidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository187_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository187_2 Repository"
    }
}

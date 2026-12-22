package com.awesomeapp.weatheridentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository186_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository186_2 Repository"
    }
}

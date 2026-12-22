package com.awesomeapp.weathercontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository88_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository88_2 Repository"
    }
}

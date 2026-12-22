package com.awesomeapp.locationidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository160_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository160_2 Repository"
    }
}

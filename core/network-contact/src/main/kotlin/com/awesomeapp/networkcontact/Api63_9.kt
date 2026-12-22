package com.awesomeapp.networkcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api63_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api63_9 API"
    }
}

package com.awesomeapp.searchcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api61_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api61_9 API"
    }
}

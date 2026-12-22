package com.awesomeapp.photocontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api94_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api94_9 API"
    }
}

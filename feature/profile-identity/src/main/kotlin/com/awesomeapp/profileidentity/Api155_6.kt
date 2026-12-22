package com.awesomeapp.profileidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api155_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api155_6 API"
    }
}

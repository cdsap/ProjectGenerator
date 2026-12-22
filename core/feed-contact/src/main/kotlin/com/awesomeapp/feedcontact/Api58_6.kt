package com.awesomeapp.feedcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api58_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api58_6 API"
    }
}

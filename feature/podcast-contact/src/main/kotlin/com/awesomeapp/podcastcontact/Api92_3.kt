package com.awesomeapp.podcastcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api92_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api92_3 API"
    }
}

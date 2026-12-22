package com.awesomeapp.playlistidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api196_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api196_3 API"
    }
}

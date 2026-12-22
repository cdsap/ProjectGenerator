package com.awesomeapp.playlistcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api245_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api245_6 API"
    }
}

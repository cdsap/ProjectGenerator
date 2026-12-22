package com.awesomeapp.playlistlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api147_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api147_3 API"
    }
}

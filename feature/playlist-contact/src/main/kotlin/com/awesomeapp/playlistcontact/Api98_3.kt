package com.awesomeapp.playlistcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api98_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api98_3 API"
    }
}

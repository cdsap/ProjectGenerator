package com.awesomeapp.video

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api44_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api44_7 API"
    }
}

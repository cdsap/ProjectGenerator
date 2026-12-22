package com.awesomeapp.gallerycontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api95_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api95_9 API"
    }
}

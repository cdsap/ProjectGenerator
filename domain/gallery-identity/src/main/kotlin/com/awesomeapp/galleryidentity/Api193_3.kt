package com.awesomeapp.galleryidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api193_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api193_3 API"
    }
}

package com.awesomeapp.gallerylogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api144_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api144_3 API"
    }
}

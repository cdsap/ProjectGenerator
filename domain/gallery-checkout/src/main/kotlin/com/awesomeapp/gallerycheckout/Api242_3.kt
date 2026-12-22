package com.awesomeapp.gallerycheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api242_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api242_3 API"
    }
}

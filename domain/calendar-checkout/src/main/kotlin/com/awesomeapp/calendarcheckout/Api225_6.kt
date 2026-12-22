package com.awesomeapp.calendarcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api225_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api225_6 API"
    }
}

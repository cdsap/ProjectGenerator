package com.awesomeapp.locationcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api209_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api209_6 API"
    }
}

package com.awesomeapp.pushcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api197_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api197_3 API"
    }
}

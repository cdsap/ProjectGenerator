package com.awesomeapp.listcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api233_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api233_3 API"
    }
}

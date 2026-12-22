package com.awesomeapp.listcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api233_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api233_6 API"
    }
}

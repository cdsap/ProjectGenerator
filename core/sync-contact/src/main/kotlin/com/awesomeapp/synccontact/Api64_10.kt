package com.awesomeapp.synccontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api64_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api64_10 API"
    }
}

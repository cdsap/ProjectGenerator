package com.awesomeapp.statusidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api173_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api173_3 API"
    }
}

package com.awesomeapp.statusidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api173_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api173_6 API"
    }
}

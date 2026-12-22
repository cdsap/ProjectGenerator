package com.awesomeapp.syncidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api162_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api162_3 API"
    }
}

package com.awesomeapp.syncidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api162_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api162_6 API"
    }
}

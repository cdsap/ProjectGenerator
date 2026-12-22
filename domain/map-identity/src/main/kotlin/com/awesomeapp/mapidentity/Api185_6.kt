package com.awesomeapp.mapidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api185_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api185_6 API"
    }
}

package com.awesomeapp.reportidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api171_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api171_3 API"
    }
}

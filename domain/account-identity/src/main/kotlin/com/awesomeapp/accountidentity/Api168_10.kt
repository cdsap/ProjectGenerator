package com.awesomeapp.accountidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api168_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api168_10 API"
    }
}

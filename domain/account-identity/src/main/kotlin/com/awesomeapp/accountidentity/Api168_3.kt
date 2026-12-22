package com.awesomeapp.accountidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api168_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api168_3 API"
    }
}

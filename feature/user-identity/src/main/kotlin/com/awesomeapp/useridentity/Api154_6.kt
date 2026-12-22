package com.awesomeapp.useridentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api154_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api154_6 API"
    }
}

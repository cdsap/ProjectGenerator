package com.awesomeapp.articlecheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api238_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api238_3 API"
    }
}

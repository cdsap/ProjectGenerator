package com.awesomeapp.documentcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api83_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api83_9 API"
    }
}

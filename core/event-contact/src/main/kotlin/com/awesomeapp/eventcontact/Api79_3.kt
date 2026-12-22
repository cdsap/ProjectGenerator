package com.awesomeapp.eventcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api79_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api79_3 API"
    }
}

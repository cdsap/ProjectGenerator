package com.awesomeapp.eventcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api79_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api79_6 API"
    }
}

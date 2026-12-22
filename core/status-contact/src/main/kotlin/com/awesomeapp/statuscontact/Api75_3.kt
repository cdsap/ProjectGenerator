package com.awesomeapp.statuscontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api75_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api75_3 API"
    }
}

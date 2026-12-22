package com.awesomeapp.pushcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api50_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api50_3 API"
    }
}

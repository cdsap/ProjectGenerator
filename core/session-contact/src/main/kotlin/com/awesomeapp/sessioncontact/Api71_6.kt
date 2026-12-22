package com.awesomeapp.sessioncontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api71_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api71_6 API"
    }
}

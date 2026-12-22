package com.awesomeapp.postcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api60_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api60_7 API"
    }
}

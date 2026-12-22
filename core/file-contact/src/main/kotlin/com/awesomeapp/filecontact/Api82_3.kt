package com.awesomeapp.filecontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api82_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api82_3 API"
    }
}

package com.awesomeapp.contactcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api51_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api51_9 API"
    }
}

package com.awesomeapp.groupcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api66_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api66_9 API"
    }
}

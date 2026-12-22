package com.awesomeapp.taskcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api77_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api77_3 API"
    }
}

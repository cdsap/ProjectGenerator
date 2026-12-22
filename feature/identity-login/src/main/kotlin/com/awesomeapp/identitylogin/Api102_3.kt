package com.awesomeapp.identitylogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api102_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api102_3 API"
    }
}

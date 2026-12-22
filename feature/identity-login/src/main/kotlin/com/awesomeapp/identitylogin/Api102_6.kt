package com.awesomeapp.identitylogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api102_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api102_6 API"
    }
}

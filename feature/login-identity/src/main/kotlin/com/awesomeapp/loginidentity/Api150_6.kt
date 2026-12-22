package com.awesomeapp.loginidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api150_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api150_6 API"
    }
}

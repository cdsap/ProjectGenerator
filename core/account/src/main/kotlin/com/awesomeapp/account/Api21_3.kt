package com.awesomeapp.account

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api21_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api21_3 API"
    }
}

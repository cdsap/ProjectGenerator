package com.awesomeapp.setting

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api20_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api20_10 API"
    }
}

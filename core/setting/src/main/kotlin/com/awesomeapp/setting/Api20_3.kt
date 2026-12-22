package com.awesomeapp.setting

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api20_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api20_3 API"
    }
}

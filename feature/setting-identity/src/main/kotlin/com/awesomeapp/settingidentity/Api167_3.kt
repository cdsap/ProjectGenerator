package com.awesomeapp.settingidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api167_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api167_3 API"
    }
}

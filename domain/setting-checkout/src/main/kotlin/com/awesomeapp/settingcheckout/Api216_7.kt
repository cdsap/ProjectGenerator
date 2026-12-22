package com.awesomeapp.settingcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api216_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api216_7 API"
    }
}

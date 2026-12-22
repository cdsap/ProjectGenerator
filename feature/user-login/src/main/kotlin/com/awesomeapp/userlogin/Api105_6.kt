package com.awesomeapp.userlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api105_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api105_6 API"
    }
}

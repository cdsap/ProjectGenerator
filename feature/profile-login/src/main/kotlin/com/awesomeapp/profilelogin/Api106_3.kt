package com.awesomeapp.profilelogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api106_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api106_3 API"
    }
}

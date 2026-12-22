package com.awesomeapp.networklogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api112_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api112_10 API"
    }
}

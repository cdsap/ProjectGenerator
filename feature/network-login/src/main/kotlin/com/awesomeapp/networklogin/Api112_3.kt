package com.awesomeapp.networklogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api112_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api112_3 API"
    }
}

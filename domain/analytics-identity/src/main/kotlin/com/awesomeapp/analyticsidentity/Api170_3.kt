package com.awesomeapp.analyticsidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api170_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api170_3 API"
    }
}

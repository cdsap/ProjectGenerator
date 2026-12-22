package com.awesomeapp.analyticscontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api72_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api72_3 API"
    }
}

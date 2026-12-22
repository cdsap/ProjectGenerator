package com.awesomeapp.mapcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api87_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api87_3 API"
    }
}

package com.awesomeapp.locationcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api62_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api62_6 API"
    }
}

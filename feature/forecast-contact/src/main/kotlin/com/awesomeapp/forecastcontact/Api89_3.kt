package com.awesomeapp.forecastcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api89_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api89_3 API"
    }
}

package com.awesomeapp.listcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api86_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api86_3 API"
    }
}

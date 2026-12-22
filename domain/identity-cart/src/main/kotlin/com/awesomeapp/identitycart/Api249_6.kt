package com.awesomeapp.identitycart

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api249_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api249_6 API"
    }
}

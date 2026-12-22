package com.awesomeapp.identitycart

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api249_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api249_3 API"
    }
}

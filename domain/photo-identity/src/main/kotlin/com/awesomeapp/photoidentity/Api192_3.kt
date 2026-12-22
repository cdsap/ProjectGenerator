package com.awesomeapp.photoidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api192_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api192_3 API"
    }
}

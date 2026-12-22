package com.awesomeapp.sessionidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api169_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api169_6 API"
    }
}

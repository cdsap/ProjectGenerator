package com.awesomeapp.messagecontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api67_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api67_3 API"
    }
}

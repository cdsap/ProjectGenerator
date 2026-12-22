package com.awesomeapp.messagecontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api67_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api67_6 API"
    }
}

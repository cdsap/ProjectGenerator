package com.awesomeapp.identityidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api151_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api151_3 API"
    }
}

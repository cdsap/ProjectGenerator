package com.awesomeapp.pushidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api148_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api148_3 API"
    }
}

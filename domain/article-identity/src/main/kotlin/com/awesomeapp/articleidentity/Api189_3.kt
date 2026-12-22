package com.awesomeapp.articleidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api189_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api189_3 API"
    }
}

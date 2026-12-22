package com.awesomeapp.articleidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api189_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api189_6 API"
    }
}

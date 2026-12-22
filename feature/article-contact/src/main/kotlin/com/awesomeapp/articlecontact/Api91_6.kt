package com.awesomeapp.articlecontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api91_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api91_6 API"
    }
}

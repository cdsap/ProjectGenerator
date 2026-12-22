package com.awesomeapp.mediacontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api96_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api96_7 API"
    }
}

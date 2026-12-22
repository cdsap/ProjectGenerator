package com.awesomeapp.mediacontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api96_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api96_3 API"
    }
}

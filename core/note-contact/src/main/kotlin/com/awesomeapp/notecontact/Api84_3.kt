package com.awesomeapp.notecontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api84_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api84_3 API"
    }
}

package com.awesomeapp.logincontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api52_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api52_3 API"
    }
}

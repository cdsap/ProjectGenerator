package com.awesomeapp.usercontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api56_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api56_10 API"
    }
}

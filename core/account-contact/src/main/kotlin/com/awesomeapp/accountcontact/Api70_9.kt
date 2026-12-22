package com.awesomeapp.accountcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api70_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api70_9 API"
    }
}

package com.awesomeapp.usercheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api203_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api203_6 API"
    }
}

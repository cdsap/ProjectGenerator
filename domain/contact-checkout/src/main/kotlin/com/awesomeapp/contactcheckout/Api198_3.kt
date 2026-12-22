package com.awesomeapp.contactcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api198_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api198_3 API"
    }
}

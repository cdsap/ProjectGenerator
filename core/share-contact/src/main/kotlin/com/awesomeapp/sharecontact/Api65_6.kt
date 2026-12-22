package com.awesomeapp.sharecontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api65_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api65_6 API"
    }
}

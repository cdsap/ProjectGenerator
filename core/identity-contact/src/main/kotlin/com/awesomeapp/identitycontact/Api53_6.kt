package com.awesomeapp.identitycontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api53_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api53_6 API"
    }
}

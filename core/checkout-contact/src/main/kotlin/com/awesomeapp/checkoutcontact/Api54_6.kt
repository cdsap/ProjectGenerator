package com.awesomeapp.checkoutcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api54_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api54_6 API"
    }
}

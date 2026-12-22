package com.awesomeapp.cartcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api55_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api55_3 API"
    }
}

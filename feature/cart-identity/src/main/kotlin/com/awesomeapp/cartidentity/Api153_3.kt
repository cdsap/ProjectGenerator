package com.awesomeapp.cartidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api153_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api153_3 API"
    }
}

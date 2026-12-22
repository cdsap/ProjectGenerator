package com.awesomeapp.checkoutcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api201_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api201_3 API"
    }
}

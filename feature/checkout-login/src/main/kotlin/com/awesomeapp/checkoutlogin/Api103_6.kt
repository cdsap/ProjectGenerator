package com.awesomeapp.checkoutlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api103_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api103_6 API"
    }
}

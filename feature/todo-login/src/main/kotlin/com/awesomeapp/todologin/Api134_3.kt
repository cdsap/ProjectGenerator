package com.awesomeapp.todologin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api134_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api134_3 API"
    }
}

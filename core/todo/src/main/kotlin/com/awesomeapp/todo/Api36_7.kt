package com.awesomeapp.todo

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api36_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api36_7 API"
    }
}

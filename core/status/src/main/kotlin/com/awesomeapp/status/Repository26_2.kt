package com.awesomeapp.status

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository26_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository26_2 Repository"
    }
}

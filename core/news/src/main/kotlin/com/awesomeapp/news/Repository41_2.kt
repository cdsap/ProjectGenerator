package com.awesomeapp.news

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository41_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository41_2 Repository"
    }
}

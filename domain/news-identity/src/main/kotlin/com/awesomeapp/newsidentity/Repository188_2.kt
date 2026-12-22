package com.awesomeapp.newsidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository188_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository188_2 Repository"
    }
}

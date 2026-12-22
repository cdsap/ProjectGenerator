package com.awesomeapp.article

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository42_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository42_2 Repository"
    }
}

package com.awesomeapp.search

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository12_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository12_2 Repository"
    }
}

package com.awesomeapp.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository14_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository14_2 Repository"
    }
}

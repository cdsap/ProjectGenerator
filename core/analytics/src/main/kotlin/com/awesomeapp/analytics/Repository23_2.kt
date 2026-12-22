package com.awesomeapp.analytics

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository23_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository23_2 Repository"
    }
}

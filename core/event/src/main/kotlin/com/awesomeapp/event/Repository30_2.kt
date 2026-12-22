package com.awesomeapp.event

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository30_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository30_2 Repository"
    }
}

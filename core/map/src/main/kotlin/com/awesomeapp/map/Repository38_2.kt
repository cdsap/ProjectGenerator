package com.awesomeapp.map

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository38_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository38_2 Repository"
    }
}

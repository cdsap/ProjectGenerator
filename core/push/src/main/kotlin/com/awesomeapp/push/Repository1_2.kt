package com.awesomeapp.push

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository1_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository1_2 Repository"
    }
}

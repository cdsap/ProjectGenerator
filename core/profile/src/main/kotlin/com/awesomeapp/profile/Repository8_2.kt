package com.awesomeapp.profile

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository8_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository8_2 Repository"
    }
}

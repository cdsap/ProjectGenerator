package com.awesomeapp.login

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository3_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository3_2 Repository"
    }
}

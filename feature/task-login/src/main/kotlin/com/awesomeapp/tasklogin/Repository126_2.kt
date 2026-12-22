package com.awesomeapp.tasklogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository126_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository126_2 Repository"
    }
}

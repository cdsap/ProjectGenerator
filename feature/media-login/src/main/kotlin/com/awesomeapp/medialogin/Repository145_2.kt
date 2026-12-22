package com.awesomeapp.medialogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository145_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository145_2 Repository"
    }
}

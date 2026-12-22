package com.awesomeapp.postlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository109_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository109_2 Repository"
    }
}

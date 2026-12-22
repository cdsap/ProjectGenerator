package com.awesomeapp.listlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository135_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository135_2 Repository"
    }
}

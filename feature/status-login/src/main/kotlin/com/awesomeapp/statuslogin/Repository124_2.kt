package com.awesomeapp.statuslogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository124_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository124_2 Repository"
    }
}

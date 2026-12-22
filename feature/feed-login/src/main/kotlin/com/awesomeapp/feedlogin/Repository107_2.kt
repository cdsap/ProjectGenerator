package com.awesomeapp.feedlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository107_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository107_2 Repository"
    }
}

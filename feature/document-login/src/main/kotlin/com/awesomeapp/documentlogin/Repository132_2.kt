package com.awesomeapp.documentlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository132_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository132_2 Repository"
    }
}

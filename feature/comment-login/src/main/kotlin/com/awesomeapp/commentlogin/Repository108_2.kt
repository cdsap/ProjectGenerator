package com.awesomeapp.commentlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository108_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository108_2 Repository"
    }
}

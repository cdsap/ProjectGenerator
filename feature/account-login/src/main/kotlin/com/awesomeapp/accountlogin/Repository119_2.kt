package com.awesomeapp.accountlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository119_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository119_2 Repository"
    }
}

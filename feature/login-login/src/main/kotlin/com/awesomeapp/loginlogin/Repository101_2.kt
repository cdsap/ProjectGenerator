package com.awesomeapp.loginlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository101_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository101_2 Repository"
    }
}

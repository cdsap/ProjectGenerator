package com.awesomeapp.loginidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository150_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository150_2 Repository"
    }
}

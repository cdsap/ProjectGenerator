package com.awesomeapp.user

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository7_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository7_2 Repository"
    }
}

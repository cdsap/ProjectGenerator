package com.awesomeapp.contactlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository100_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository100_2 Repository"
    }
}

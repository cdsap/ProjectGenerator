package com.awesomeapp.pushcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository197_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository197_2 Repository"
    }
}

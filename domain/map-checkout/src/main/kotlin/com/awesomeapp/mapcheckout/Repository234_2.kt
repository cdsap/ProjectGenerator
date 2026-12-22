package com.awesomeapp.mapcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository234_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository234_2 Repository"
    }
}

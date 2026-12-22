package com.awesomeapp.notificationcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository215_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository215_2 Repository"
    }
}

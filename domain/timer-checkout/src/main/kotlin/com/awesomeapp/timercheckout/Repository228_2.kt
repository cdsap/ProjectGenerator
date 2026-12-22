package com.awesomeapp.timercheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository228_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository228_2 Repository"
    }
}

package com.awesomeapp.messagecheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository214_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository214_2 Repository"
    }
}

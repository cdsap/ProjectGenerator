package com.awesomeapp.reportcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository220_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository220_2 Repository"
    }
}

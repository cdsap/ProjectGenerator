package com.awesomeapp.networkcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository210_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository210_2 Repository"
    }
}

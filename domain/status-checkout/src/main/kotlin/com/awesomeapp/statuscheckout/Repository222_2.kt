package com.awesomeapp.statuscheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository222_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository222_2 Repository"
    }
}

package com.awesomeapp.groupcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository213_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository213_2 Repository"
    }
}

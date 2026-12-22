package com.awesomeapp.calendarcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository225_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository225_2 Repository"
    }
}

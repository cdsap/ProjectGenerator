package com.awesomeapp.groupidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository164_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository164_2 Repository"
    }
}

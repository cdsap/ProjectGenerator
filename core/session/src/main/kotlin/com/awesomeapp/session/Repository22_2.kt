package com.awesomeapp.session

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository22_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository22_2 Repository"
    }
}

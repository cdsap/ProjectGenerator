package com.awesomeapp.postcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository207_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository207_2 Repository"
    }
}

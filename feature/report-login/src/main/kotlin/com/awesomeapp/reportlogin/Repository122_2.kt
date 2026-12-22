package com.awesomeapp.reportlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository122_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository122_2 Repository"
    }
}

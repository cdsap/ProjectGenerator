package com.awesomeapp.podcastlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository141_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository141_2 Repository"
    }
}

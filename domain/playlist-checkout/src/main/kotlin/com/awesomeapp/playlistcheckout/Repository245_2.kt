package com.awesomeapp.playlistcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository245_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository245_2 Repository"
    }
}

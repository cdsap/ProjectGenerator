package com.awesomeapp.audio

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository48_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository48_2 Repository"
    }
}

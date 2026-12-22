package com.awesomeapp.photologin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository143_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository143_2 Repository"
    }
}

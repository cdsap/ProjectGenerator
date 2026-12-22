package com.awesomeapp.notelogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository133_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository133_2 Repository"
    }
}

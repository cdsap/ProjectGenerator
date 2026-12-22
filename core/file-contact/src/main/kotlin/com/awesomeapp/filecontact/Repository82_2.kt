package com.awesomeapp.filecontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository82_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository82_2 Repository"
    }
}

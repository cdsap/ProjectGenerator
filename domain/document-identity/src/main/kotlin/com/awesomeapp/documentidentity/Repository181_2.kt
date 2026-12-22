package com.awesomeapp.documentidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository181_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository181_2 Repository"
    }
}

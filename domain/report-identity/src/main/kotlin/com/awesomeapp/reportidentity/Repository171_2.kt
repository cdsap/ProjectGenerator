package com.awesomeapp.reportidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository171_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository171_2 Repository"
    }
}

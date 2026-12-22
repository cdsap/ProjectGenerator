package com.awesomeapp.shareidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository163_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository163_2 Repository"
    }
}

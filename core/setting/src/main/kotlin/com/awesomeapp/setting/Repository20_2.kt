package com.awesomeapp.setting

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository20_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository20_2 Repository"
    }
}

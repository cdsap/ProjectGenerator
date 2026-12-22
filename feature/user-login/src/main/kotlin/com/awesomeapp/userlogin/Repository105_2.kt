package com.awesomeapp.userlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository105_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository105_2 Repository"
    }
}

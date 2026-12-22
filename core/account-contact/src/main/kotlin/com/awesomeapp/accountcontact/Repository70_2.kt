package com.awesomeapp.accountcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository70_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository70_2 Repository"
    }
}

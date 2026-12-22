package com.awesomeapp.todoidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository183_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository183_2 Repository"
    }
}

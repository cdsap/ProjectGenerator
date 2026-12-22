package com.awesomeapp.todo

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository36_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository36_2 Repository"
    }
}

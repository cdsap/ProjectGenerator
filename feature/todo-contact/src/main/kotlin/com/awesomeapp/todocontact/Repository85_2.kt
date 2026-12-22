package com.awesomeapp.todocontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository85_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository85_2 Repository"
    }
}

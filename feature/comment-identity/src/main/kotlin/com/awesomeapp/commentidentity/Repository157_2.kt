package com.awesomeapp.commentidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository157_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository157_2 Repository"
    }
}

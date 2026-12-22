package com.awesomeapp.locationlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository111_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository111_2 Repository"
    }
}

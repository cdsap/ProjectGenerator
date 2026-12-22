package com.awesomeapp.identitycheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository200_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository200_2 Repository"
    }
}

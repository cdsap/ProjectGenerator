package com.awesomeapp.searchcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository61_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository61_2 Repository"
    }
}

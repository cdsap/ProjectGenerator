package com.awesomeapp.locationcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository62_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository62_2 Repository"
    }
}

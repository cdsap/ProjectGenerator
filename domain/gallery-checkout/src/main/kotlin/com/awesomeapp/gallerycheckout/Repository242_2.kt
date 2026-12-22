package com.awesomeapp.gallerycheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository242_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository242_2 Repository"
    }
}

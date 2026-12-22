package com.awesomeapp.contactcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository51_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository51_2 Repository"
    }
}

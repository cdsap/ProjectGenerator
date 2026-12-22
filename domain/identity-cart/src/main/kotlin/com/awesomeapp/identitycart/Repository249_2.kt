package com.awesomeapp.identitycart

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository249_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository249_2 Repository"
    }
}

package com.awesomeapp.cartcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository55_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository55_2 Repository"
    }
}

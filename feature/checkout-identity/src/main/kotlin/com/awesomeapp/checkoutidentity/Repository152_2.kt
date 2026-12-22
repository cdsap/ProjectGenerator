package com.awesomeapp.checkoutidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository152_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository152_2 Repository"
    }
}

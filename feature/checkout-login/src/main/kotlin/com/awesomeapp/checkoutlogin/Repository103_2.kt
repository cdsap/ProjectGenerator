package com.awesomeapp.checkoutlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository103_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository103_2 Repository"
    }
}

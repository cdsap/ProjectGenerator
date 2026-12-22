package com.awesomeapp.logincheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository199_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository199_2 Repository"
    }
}

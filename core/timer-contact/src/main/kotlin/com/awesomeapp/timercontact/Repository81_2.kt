package com.awesomeapp.timercontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository81_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository81_2 Repository"
    }
}

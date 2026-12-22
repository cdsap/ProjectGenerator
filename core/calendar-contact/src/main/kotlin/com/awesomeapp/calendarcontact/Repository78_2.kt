package com.awesomeapp.calendarcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository78_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository78_2 Repository"
    }
}

package com.awesomeapp.reportcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository73_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository73_2 Repository"
    }
}

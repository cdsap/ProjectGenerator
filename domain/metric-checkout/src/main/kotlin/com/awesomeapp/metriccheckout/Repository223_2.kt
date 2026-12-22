package com.awesomeapp.metriccheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository223_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository223_2 Repository"
    }
}

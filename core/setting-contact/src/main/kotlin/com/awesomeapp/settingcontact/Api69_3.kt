package com.awesomeapp.settingcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api69_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api69_3 API"
    }
}

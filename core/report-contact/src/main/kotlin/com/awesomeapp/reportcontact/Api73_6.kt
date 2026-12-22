package com.awesomeapp.reportcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api73_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api73_6 API"
    }
}

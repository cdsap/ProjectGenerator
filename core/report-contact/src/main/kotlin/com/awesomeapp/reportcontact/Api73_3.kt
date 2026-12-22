package com.awesomeapp.reportcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api73_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api73_3 API"
    }
}

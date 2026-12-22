package com.awesomeapp.galleryidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository193_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository193_2 Repository"
    }
}

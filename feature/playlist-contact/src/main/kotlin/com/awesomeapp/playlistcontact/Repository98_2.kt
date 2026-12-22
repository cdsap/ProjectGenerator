package com.awesomeapp.playlistcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class Repository98_2(

) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
        "Data from Repository98_2 Repository"
    }
}

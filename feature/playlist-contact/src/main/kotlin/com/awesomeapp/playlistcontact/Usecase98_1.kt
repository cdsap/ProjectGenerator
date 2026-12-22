package com.awesomeapp.playlistcontact

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase98_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase98_1 UseCase")
    }
}

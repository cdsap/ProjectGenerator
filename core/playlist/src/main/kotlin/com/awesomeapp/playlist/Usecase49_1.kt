package com.awesomeapp.playlist

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase49_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase49_1 UseCase")
    }
}

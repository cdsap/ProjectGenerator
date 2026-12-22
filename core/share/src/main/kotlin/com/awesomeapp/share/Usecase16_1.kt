package com.awesomeapp.share

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase16_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase16_1 UseCase")
    }
}

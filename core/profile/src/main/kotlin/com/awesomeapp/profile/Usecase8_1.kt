package com.awesomeapp.profile

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase8_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase8_1 UseCase")
    }
}

package com.awesomeapp.eventlogin

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase128_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase128_1 UseCase")
    }
}

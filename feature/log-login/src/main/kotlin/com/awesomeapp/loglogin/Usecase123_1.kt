package com.awesomeapp.loglogin

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase123_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase123_1 UseCase")
    }
}

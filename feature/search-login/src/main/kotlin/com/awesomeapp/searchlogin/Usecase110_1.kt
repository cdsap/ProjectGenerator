package com.awesomeapp.searchlogin

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase110_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase110_1 UseCase")
    }
}

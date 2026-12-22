package com.awesomeapp.news

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase41_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase41_1 UseCase")
    }
}

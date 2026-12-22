package com.awesomeapp.calendar

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase29_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase29_1 UseCase")
    }
}

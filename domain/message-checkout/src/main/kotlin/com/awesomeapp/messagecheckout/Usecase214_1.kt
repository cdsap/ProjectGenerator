package com.awesomeapp.messagecheckout

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase214_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase214_1 UseCase")
    }
}

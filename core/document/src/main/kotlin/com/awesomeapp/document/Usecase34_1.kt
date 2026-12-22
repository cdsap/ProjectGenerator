package com.awesomeapp.document

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase34_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase34_1 UseCase")
    }
}

package com.awesomeapp.filecontact

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase82_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase82_1 UseCase")
    }
}

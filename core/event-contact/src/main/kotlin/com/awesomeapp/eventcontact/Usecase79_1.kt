package com.awesomeapp.eventcontact

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase79_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase79_1 UseCase")
    }
}

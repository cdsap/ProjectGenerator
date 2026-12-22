package com.awesomeapp.alarmcontact

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase80_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase80_1 UseCase")
    }
}

package com.awesomeapp.timercheckout

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase228_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase228_1 UseCase")
    }
}

package com.awesomeapp.alarmlogin

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase129_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase129_1 UseCase")
    }
}

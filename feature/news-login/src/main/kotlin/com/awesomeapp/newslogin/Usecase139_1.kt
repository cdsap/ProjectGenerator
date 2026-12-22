package com.awesomeapp.newslogin

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase139_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase139_1 UseCase")
    }
}

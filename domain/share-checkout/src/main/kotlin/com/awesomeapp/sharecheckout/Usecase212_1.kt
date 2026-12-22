package com.awesomeapp.sharecheckout

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase212_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase212_1 UseCase")
    }
}

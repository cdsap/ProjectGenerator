package com.awesomeapp.usercheckout

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase203_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase203_1 UseCase")
    }
}

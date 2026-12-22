package com.awesomeapp.contactcheckout

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase198_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase198_1 UseCase")
    }
}

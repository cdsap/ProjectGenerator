package com.awesomeapp.sharecontact

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase65_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase65_1 UseCase")
    }
}

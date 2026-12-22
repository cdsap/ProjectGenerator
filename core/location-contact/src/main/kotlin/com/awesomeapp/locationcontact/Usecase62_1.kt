package com.awesomeapp.locationcontact

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class Usecase62_1 {
    operator fun invoke(): Flow<String> = flow {
        emit("Data from Usecase62_1 UseCase")
    }
}

package consumer

import producer.Producer

fun answer() = Producer().value() + 1

package br.unimes.tarefa4

data class User(
    val name: String,
    var password: String,
    var isBlocked: Boolean = false,
    var failedAttempts: Int = 0
)

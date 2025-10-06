package br.unimes.tarefa4

class UserManager {

    private val users = mutableListOf<User>()


    fun isUserExists(name: String): Boolean {
        return users.any { it.name.equals(name, ignoreCase = true) }
    }


    fun registerUser(name: String, password: String): Boolean {
        if (isUserExists(name)) return false
        users.add(User(name, password))
        return true
    }


    fun authenticateUser(name: String, password: String): Boolean {
        val user = users.find { it.name.equals(name, ignoreCase = true) } ?: return false

        if (user.isBlocked) return false

        return if (user.password == password) {
            user.failedAttempts = 0 // Reset tentativas
            true
        } else {
            user.failedAttempts++
            if (user.failedAttempts >= 3) {
                user.isBlocked = true
            }
            false
        }
    }
}

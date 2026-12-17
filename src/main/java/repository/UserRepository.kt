package id.antasari.p06.wargahub.repository

import id.antasari.p06.wargahub.model.User

class UserRepository {

    private val users = mutableListOf<User>()

    fun register(user: User): Boolean {
        if (users.any { it.email == user.email }) {
            return false
        }

        users.add(user)
        return true
    }

    fun login(email: String, password: String): User? {
        return users.find { it.email == email }
    }

    fun getAllUsers(): List<User> {
        return users
    }
}
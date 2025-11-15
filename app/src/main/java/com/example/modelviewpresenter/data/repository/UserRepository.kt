class UserRepository {

    private var mockUser = User("ID_123", "Enrique Diaz", "Activo")

    fun getUser(): User {
        return mockUser
    }

    fun updateUserStatus(): User {
        mockUser.status = if (mockUser.status == "Activo") "Inactivo" else "Activo"
        return mockUser
    }
}
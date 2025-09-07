package com.example.joyride7.data

import com.example.joyride7.data.model.User
import com.example.joyride7.data.model.UsersRepository
import kotlinx.coroutines.flow.Flow


/* Essentially takes an userDao instance then maps the Dao implementation to repository methods*/
class OfflineUsersRepository(private val userDao: UserDao) :
    UsersRepository {
    override fun getAllUsersStream(): Flow<List<User>> =
        userDao.getAllUsers()

    override fun getUserStreamById(id: Int): Flow<User?> =
        userDao.getUserById(id)

    override suspend fun insertUser(user: User) =
        userDao.insert(user)

    override suspend fun deleteUser(user: User) =
        userDao.delete(user)

    override suspend fun updateUser(user: User) =
        userDao.update(user)

    override suspend fun deleteUserById(id: Int) = userDao.deleteUserById(id)

//    override suspend fun getUserById(id: Int): = userDao.getUserById(id)
}
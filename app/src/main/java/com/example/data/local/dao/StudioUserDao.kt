package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.local.entities.StudioUserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StudioUserDao {
  @Query("SELECT * FROM studio_users WHERE studioUserId = :userId OR email = :userId LIMIT 1")
  suspend fun findByUserIdOrEmail(userId: String): StudioUserEntity?

  @Query("SELECT * FROM studio_users WHERE email = :email LIMIT 1")
  suspend fun findByEmail(email: String): StudioUserEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertUser(user: StudioUserEntity)

  @Update
  suspend fun updateUser(user: StudioUserEntity)

  @Query("UPDATE studio_users SET passwordHash = :newPassword WHERE studioUserId = :userId OR email = :userId")
  suspend fun updatePassword(userId: String, newPassword: String): Int

  @Query("SELECT * FROM studio_users")
  fun getAllStudioUsers(): Flow<List<StudioUserEntity>>
}

package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.local.entities.CustomerUserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CustomerUserDao {
  @Query("SELECT * FROM customer_users WHERE userId = :idOrEmail OR email = :idOrEmail OR phoneNumber = :idOrEmail LIMIT 1")
  suspend fun findByIdOrEmailOrPhone(idOrEmail: String): CustomerUserEntity?

  @Query("SELECT * FROM customer_users WHERE email = :email LIMIT 1")
  suspend fun findByEmail(email: String): CustomerUserEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertCustomer(customer: CustomerUserEntity)

  @Update
  suspend fun updateCustomer(customer: CustomerUserEntity)

  @Query("UPDATE customer_users SET passwordHash = :newPassword WHERE userId = :idOrEmail OR email = :idOrEmail OR phoneNumber = :idOrEmail")
  suspend fun updatePassword(idOrEmail: String, newPassword: String): Int

  @Query("UPDATE customer_users SET rewardPoints = :points, membershipTier = :tier WHERE userId = :userId")
  suspend fun updateCustomerTierAndPoints(userId: String, tier: String, points: Int): Int

  @Query("DELETE FROM customer_users WHERE userId = :userId")
  suspend fun deleteCustomer(userId: String): Int

  @Query("SELECT * FROM customer_users")
  fun getAllCustomers(): Flow<List<CustomerUserEntity>>
}

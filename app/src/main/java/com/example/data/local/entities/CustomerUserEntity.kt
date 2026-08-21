package com.example.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "customer_users")
data class CustomerUserEntity(
  @PrimaryKey
  val userId: String,
  val fullName: String,
  val email: String,
  val phoneNumber: String,
  val passwordHash: String,
  val defaultAddress: String = "742 Evergreen Terrace, Apt 4B, Portland, OR 97201",
  val membershipTier: String = "More Club Gold Member",
  val rewardPoints: Int = 450,
  val createdAt: Long = System.currentTimeMillis()
)

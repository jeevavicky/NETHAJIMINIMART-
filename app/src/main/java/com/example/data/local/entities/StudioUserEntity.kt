package com.example.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "studio_users")
data class StudioUserEntity(
  @PrimaryKey
  val studioUserId: String,
  val studioName: String,
  val artisanName: String,
  val email: String,
  val passwordHash: String,
  val location: String,
  val craftSpecialty: String,
  val registeredAt: Long = System.currentTimeMillis()
)

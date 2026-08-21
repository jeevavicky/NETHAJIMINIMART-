package com.example.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notifications")
data class NotificationEntity(
  @PrimaryKey(autoGenerate = true)
  val id: Long = 0,
  val title: String,
  val body: String,
  val timestamp: Long = System.currentTimeMillis(),
  val type: String, // "ORDER_STATUS", "INVENTORY_ALERT", "ARTISAN_UPDATE", "PAYMENT_CONFIRMED"
  val isRead: Boolean = false,
  val relatedOrderId: String? = null
)

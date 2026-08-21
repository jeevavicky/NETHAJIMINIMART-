package com.example.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(
  @PrimaryKey
  val orderId: String, // e.g. "AC-78241"
  val orderTimestamp: Long = System.currentTimeMillis(),
  val status: String, // "Crafting in Studio", "Quality & Packaging", "In Transit", "Out for Delivery", "Delivered"
  val statusCode: Int = 1, // 1..5 for timeline steps
  val totalAmount: Double,
  val itemCount: Int,
  val itemsSummary: String, // Formatted summary of purchased items
  val shippingName: String,
  val shippingAddress: String,
  val shippingCity: String,
  val shippingZip: String,
  val shippingPhone: String,
  val paymentMethod: String,
  val courierPartner: String = "EcoCraft Green Logistics",
  val courierDriverName: String = "Marcus Vance",
  val courierPhone: String = "+1 (555) 382-9104",
  val currentLocationDesc: String = "Artisan Studio Workshop, Portland OR",
  val etaMinutes: Int = 35,
  val trackingProgressPercent: Float = 0.2f
)

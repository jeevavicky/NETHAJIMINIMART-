package com.example.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
  @PrimaryKey(autoGenerate = true)
  val id: Long = 0,
  val title: String,
  val artisanName: String,
  val artisanLocation: String,
  val category: String,
  val price: Double,
  val originalPrice: Double? = null,
  val stockQuantity: Int,
  val rating: Float,
  val reviewCount: Int,
  val description: String,
  val materials: String,
  val dimensions: String,
  val craftingTimeDays: Int,
  val leadTimeDesc: String,
  val craftTechnique: String,
  val isFeatured: Boolean = false,
  val imageThemeKey: String,
  val customBadge: String? = null,
  val isLowStockAlert: Boolean = false,
  val customImageUri: String? = null
)

package com.example.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reviews")
data class ReviewEntity(
  @PrimaryKey(autoGenerate = true)
  val id: Long = 0,
  val productId: Long,
  val reviewerName: String,
  val rating: Int, // 1..5
  val comment: String,
  val craftQualityTag: String, // e.g. "Exceptional Craftsmanship", "Heirloom Quality", "Sublime Texture", "Gift Packaging"
  val imageUri: String? = null, // Path to uploaded photo or sample identifier
  val dateFormatted: String,
  val helpfulVotes: Int = 0,
  val isVerifiedPurchase: Boolean = true
)

package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.local.entities.ReviewEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ReviewDao {
  @Query("SELECT * FROM reviews WHERE productId = :productId ORDER BY id DESC")
  fun getReviewsForProduct(productId: Long): Flow<List<ReviewEntity>>

  @Query("SELECT * FROM reviews ORDER BY id DESC")
  fun getAllReviews(): Flow<List<ReviewEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertReview(review: ReviewEntity): Long

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertReviews(reviews: List<ReviewEntity>)

  @Query("UPDATE reviews SET helpfulVotes = helpfulVotes + 1 WHERE id = :id")
  suspend fun upvoteReview(id: Long)

  @Query("SELECT COUNT(*) FROM reviews")
  suspend fun getReviewCount(): Int
}

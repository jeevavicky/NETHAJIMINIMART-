package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.local.entities.OrderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {
  @Query("SELECT * FROM orders ORDER BY orderTimestamp DESC")
  fun getAllOrders(): Flow<List<OrderEntity>>

  @Query("SELECT * FROM orders WHERE orderId = :orderId")
  fun getOrderById(orderId: String): Flow<OrderEntity?>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertOrder(order: OrderEntity)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertOrders(orders: List<OrderEntity>)

  @Update
  suspend fun updateOrder(order: OrderEntity)

  @Query("UPDATE orders SET statusCode = :newCode, status = :newStatus, trackingProgressPercent = :progress, currentLocationDesc = :location, etaMinutes = :eta WHERE orderId = :orderId")
  suspend fun updateTrackingStatus(
    orderId: String,
    newCode: Int,
    newStatus: String,
    progress: Float,
    location: String,
    eta: Int
  )

  @Query("DELETE FROM orders WHERE orderId = :orderId")
  suspend fun deleteOrder(orderId: String): Int

  @Query("UPDATE orders SET courierDriverName = :driverName, courierPhone = :driverPhone WHERE orderId = :orderId")
  suspend fun updateDriverInfo(orderId: String, driverName: String, driverPhone: String): Int

  @Query("SELECT COUNT(*) FROM orders")
  suspend fun getOrderCount(): Int
}

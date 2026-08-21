package com.example.data.remote

import android.util.Log
import com.example.data.local.entities.OrderEntity
import com.example.data.local.entities.ProductEntity
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.tasks.await

class FirestoreSyncManager {

  private val TAG = "FirestoreSyncManager"

  private val firestore: FirebaseFirestore? by lazy {
    try {
      FirebaseFirestore.getInstance()
    } catch (e: Exception) {
      Log.w(TAG, "Firestore not initialized (likely missing google-services.json): ${e.message}")
      null
    }
  }

  suspend fun syncProductToFirestore(product: ProductEntity) {
    val db = firestore ?: return
    try {
      val data = hashMapOf(
        "id" to product.id,
        "title" to product.title,
        "category" to product.category,
        "price" to product.price,
        "originalPrice" to product.originalPrice,
        "stockQuantity" to product.stockQuantity,
        "artisanName" to product.artisanName,
        "artisanLocation" to product.artisanLocation,
        "description" to product.description,
        "materials" to product.materials,
        "dimensions" to product.dimensions,
        "craftingTimeDays" to product.craftingTimeDays,
        "leadTimeDesc" to product.leadTimeDesc,
        "craftTechnique" to product.craftTechnique,
        "isFeatured" to product.isFeatured,
        "imageThemeKey" to product.imageThemeKey,
        "customBadge" to product.customBadge,
        "isLowStockAlert" to product.isLowStockAlert,
        "rating" to product.rating,
        "reviewCount" to product.reviewCount,
        "updatedAt" to System.currentTimeMillis()
      )
      db.collection("products")
        .document(product.id.toString())
        .set(data, SetOptions.merge())
        .await()
      Log.d(TAG, "Synced product ${product.id} to Firestore")
    } catch (e: Exception) {
      Log.w(TAG, "Failed to sync product to Firestore: ${e.message}")
    }
  }

  suspend fun syncStockToFirestore(productId: Long, newStock: Int) {
    val db = firestore ?: return
    try {
      val data = mapOf(
        "stockQuantity" to newStock,
        "isLowStockAlert" to (newStock <= 3),
        "updatedAt" to System.currentTimeMillis()
      )
      db.collection("products")
        .document(productId.toString())
        .set(data, SetOptions.merge())
        .await()
      Log.d(TAG, "Synced stock for product $productId to Firestore: $newStock")
    } catch (e: Exception) {
      Log.w(TAG, "Failed to sync stock to Firestore: ${e.message}")
    }
  }

  suspend fun syncOrderToFirestore(order: OrderEntity) {
    val db = firestore ?: return
    try {
      val data = hashMapOf(
        "orderId" to order.orderId,
        "orderTimestamp" to order.orderTimestamp,
        "status" to order.status,
        "statusCode" to order.statusCode,
        "totalAmount" to order.totalAmount,
        "itemCount" to order.itemCount,
        "itemsSummary" to order.itemsSummary,
        "shippingName" to order.shippingName,
        "shippingAddress" to order.shippingAddress,
        "shippingCity" to order.shippingCity,
        "shippingZip" to order.shippingZip,
        "shippingPhone" to order.shippingPhone,
        "paymentMethod" to order.paymentMethod,
        "courierPartner" to order.courierPartner,
        "courierDriverName" to order.courierDriverName,
        "courierPhone" to order.courierPhone,
        "currentLocationDesc" to order.currentLocationDesc,
        "etaMinutes" to order.etaMinutes,
        "trackingProgressPercent" to order.trackingProgressPercent,
        "updatedAt" to System.currentTimeMillis()
      )
      db.collection("orders")
        .document(order.orderId)
        .set(data, SetOptions.merge())
        .await()
      Log.d(TAG, "Synced order ${order.orderId} to Firestore")
    } catch (e: Exception) {
      Log.w(TAG, "Failed to sync order to Firestore: ${e.message}")
    }
  }

  suspend fun syncOrderStatusToFirestore(
    orderId: String,
    statusCode: Int,
    status: String,
    progress: Float,
    location: String,
    eta: Int
  ) {
    val db = firestore ?: return
    try {
      val data = mapOf(
        "statusCode" to statusCode,
        "status" to status,
        "trackingProgressPercent" to progress,
        "currentLocationDesc" to location,
        "etaMinutes" to eta,
        "updatedAt" to System.currentTimeMillis()
      )
      db.collection("orders")
        .document(orderId)
        .set(data, SetOptions.merge())
        .await()
      Log.d(TAG, "Synced tracking update for order $orderId to Firestore")
    } catch (e: Exception) {
      Log.w(TAG, "Failed to sync order tracking to Firestore: ${e.message}")
    }
  }

  suspend fun syncDriverToFirestore(orderId: String, driverName: String, driverPhone: String) {
    val db = firestore ?: return
    try {
      val data = mapOf(
        "courierDriverName" to driverName,
        "courierPhone" to driverPhone,
        "updatedAt" to System.currentTimeMillis()
      )
      db.collection("orders")
        .document(orderId)
        .set(data, SetOptions.merge())
        .await()
      Log.d(TAG, "Synced driver info for order $orderId to Firestore")
    } catch (e: Exception) {
      Log.w(TAG, "Failed to sync driver info to Firestore: ${e.message}")
    }
  }
}

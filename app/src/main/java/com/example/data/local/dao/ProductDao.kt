package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.local.entities.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
  @Query("SELECT * FROM products ORDER BY isFeatured DESC, rating DESC")
  fun getAllProducts(): Flow<List<ProductEntity>>

  @Query("SELECT * FROM products WHERE id = :id")
  fun getProductById(id: Long): Flow<ProductEntity?>

  @Query("SELECT * FROM products WHERE category = :category")
  fun getProductsByCategory(category: String): Flow<List<ProductEntity>>

  @Query("SELECT * FROM products WHERE stockQuantity <= 5 ORDER BY stockQuantity ASC")
  fun getLowStockProducts(): Flow<List<ProductEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertProducts(products: List<ProductEntity>)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertProduct(product: ProductEntity): Long

  @Update
  suspend fun updateProduct(product: ProductEntity)

  @Query("UPDATE products SET customImageUri = :imageUri WHERE id = :id")
  suspend fun updateProductImage(id: Long, imageUri: String)

  @Query("UPDATE products SET stockQuantity = :newStock WHERE id = :id")
  suspend fun updateStock(id: Long, newStock: Int)

  @Query("UPDATE products SET reviewCount = reviewCount + 1, rating = :newRating WHERE id = :id")
  suspend fun updateRating(id: Long, newRating: Float)

  @Query("DELETE FROM products WHERE id = :id")
  suspend fun deleteProduct(id: Long): Int

  @Query("UPDATE products SET stockQuantity = stockQuantity + :amount WHERE stockQuantity <= :threshold")
  suspend fun bulkRestockLowInventory(threshold: Int = 5, amount: Int = 10): Int

  @Query("SELECT COUNT(*) FROM products")
  suspend fun getProductCount(): Int

  @Query("DELETE FROM products")
  suspend fun deleteAllProducts(): Int
}

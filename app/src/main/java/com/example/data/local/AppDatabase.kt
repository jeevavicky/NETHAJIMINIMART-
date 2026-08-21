package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.local.dao.CartDao
import com.example.data.local.dao.CustomerUserDao
import com.example.data.local.dao.NotificationDao
import com.example.data.local.dao.OrderDao
import com.example.data.local.dao.ProductDao
import com.example.data.local.dao.ReviewDao
import com.example.data.local.dao.StudioUserDao
import com.example.data.local.entities.CartItemEntity
import com.example.data.local.entities.CustomerUserEntity
import com.example.data.local.entities.NotificationEntity
import com.example.data.local.entities.OrderEntity
import com.example.data.local.entities.ProductEntity
import com.example.data.local.entities.ReviewEntity
import com.example.data.local.entities.StudioUserEntity

@Database(
  entities = [
    ProductEntity::class,
    CartItemEntity::class,
    OrderEntity::class,
    ReviewEntity::class,
    NotificationEntity::class,
    StudioUserEntity::class,
    CustomerUserEntity::class
  ],
  version = 6,
  exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
  abstract fun productDao(): ProductDao
  abstract fun cartDao(): CartDao
  abstract fun orderDao(): OrderDao
  abstract fun reviewDao(): ReviewDao
  abstract fun notificationDao(): NotificationDao
  abstract fun studioUserDao(): StudioUserDao
  abstract fun customerUserDao(): CustomerUserDao

  companion object {
    @Volatile
    private var INSTANCE: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
      return INSTANCE ?: synchronized(this) {
        val instance = Room.databaseBuilder(
          context.applicationContext,
          AppDatabase::class.java,
          "artisan_craft_database"
        )
          .fallbackToDestructiveMigration(true)
          .build()
        INSTANCE = instance
        instance
      }
    }
  }
}

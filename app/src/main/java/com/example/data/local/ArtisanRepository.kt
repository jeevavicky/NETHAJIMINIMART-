package com.example.data.local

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
import com.example.data.remote.FirestoreSyncManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlin.random.Random

data class CartItemWithProduct(
  val cartItem: CartItemEntity,
  val product: ProductEntity
)

class ArtisanRepository(
  private val productDao: ProductDao,
  private val cartDao: CartDao,
  private val orderDao: OrderDao,
  private val reviewDao: ReviewDao,
  private val notificationDao: NotificationDao,
  private val studioUserDao: StudioUserDao,
  private val customerUserDao: CustomerUserDao
) {
  private val firestoreSync = FirestoreSyncManager()
  val allProducts: Flow<List<ProductEntity>> = productDao.getAllProducts()
  val lowStockProducts: Flow<List<ProductEntity>> = productDao.getLowStockProducts()
  val cartItems: Flow<List<CartItemEntity>> = cartDao.getCartItems()
  val allOrders: Flow<List<OrderEntity>> = orderDao.getAllOrders()
  val allNotifications: Flow<List<NotificationEntity>> = notificationDao.getAllNotifications()
  val unreadNotificationsCount: Flow<Int> = notificationDao.getUnreadCount()
  val allStudioUsers: Flow<List<StudioUserEntity>> = studioUserDao.getAllStudioUsers()
  val allCustomers: Flow<List<CustomerUserEntity>> = customerUserDao.getAllCustomers()

  suspend fun initializeSeedDataIfNeeded() {
    if (productDao.getProductCount() < 10) {
      productDao.deleteAllProducts()
      productDao.insertProducts(SeedData.getInitialProducts())
    }
    if (reviewDao.getReviewCount() == 0) {
      reviewDao.insertReviews(SeedData.getInitialReviews())
    }
    if (orderDao.getOrderCount() == 0) {
      orderDao.insertOrders(SeedData.getInitialOrders())
    }
    if (notificationDao.getNotificationCount() == 0) {
      notificationDao.insertNotifications(SeedData.getInitialNotifications())
    }
    // Seed default customer user
    if (customerUserDao.findByIdOrEmailOrPhone("keerthi.vicky@example.com") == null) {
      customerUserDao.insertCustomer(
        CustomerUserEntity(
          userId = "keerthi_vicky",
          fullName = "Keerthi Vicky",
          email = "keerthi.vicky@example.com",
          phoneNumber = "+1 (555) 492-3810",
          passwordHash = "password123",
          defaultAddress = "742 Evergreen Terrace, Apt 4B, Portland, OR 97201",
          membershipTier = "More Club Gold Member",
          rewardPoints = 520
        )
      )
      customerUserDao.insertCustomer(
        CustomerUserEntity(
          userId = "sarah_chen",
          fullName = "Sarah Chen",
          email = "sarah.chen@example.com",
          phoneNumber = "+1 (555) 839-2041",
          passwordHash = "password123",
          defaultAddress = "1204 Pine St, Suite 8, Seattle, WA 98101",
          membershipTier = "More Club Platinum",
          rewardPoints = 1250
        )
      )
    }
  }

  fun getProductById(id: Long): Flow<ProductEntity?> = productDao.getProductById(id)

  fun getReviewsForProduct(productId: Long): Flow<List<ReviewEntity>> =
    reviewDao.getReviewsForProduct(productId)

  fun getOrderById(orderId: String): Flow<OrderEntity?> = orderDao.getOrderById(orderId)

  suspend fun addToCart(productId: Long, quantity: Int = 1, customNote: String = "", customEngraving: String = "") {
    val existing = cartDao.getCartItemByProduct(productId)
    if (existing != null) {
      cartDao.updateCartItem(
        existing.copy(
          quantity = existing.quantity + quantity,
          customGiftNote = if (customNote.isNotBlank()) customNote else existing.customGiftNote,
          customEngraving = if (customEngraving.isNotBlank()) customEngraving else existing.customEngraving
        )
      )
    } else {
      cartDao.insertCartItem(
        CartItemEntity(
          productId = productId,
          quantity = quantity,
          customGiftNote = customNote,
          customEngraving = customEngraving
        )
      )
    }
  }

  suspend fun updateCartQuantity(cartItemId: Long, newQuantity: Int) {
    if (newQuantity <= 0) {
      cartDao.deleteCartItem(cartItemId)
    } else {
      // Find item
      val items = cartDao.getCartItems().firstOrNull() ?: emptyList()
      val item = items.find { it.id == cartItemId }
      if (item != null) {
        cartDao.updateCartItem(item.copy(quantity = newQuantity))
      }
    }
  }

  suspend fun removeFromCart(cartItemId: Long) {
    cartDao.deleteCartItem(cartItemId)
  }

  suspend fun clearCart() {
    cartDao.clearCart()
  }

  suspend fun placeOrder(
    shippingName: String,
    shippingAddress: String,
    shippingCity: String,
    shippingZip: String,
    shippingPhone: String,
    paymentMethod: String,
    cartItemsWithProduct: List<CartItemWithProduct>,
    totalAmount: Double
  ): OrderEntity {
    val randomIdNum = Random.nextInt(10000, 99999)
    val orderId = "AC-$randomIdNum"
    val summary = cartItemsWithProduct.joinToString(", ") { "${it.cartItem.quantity}x ${it.product.title}" }

    val newOrder = OrderEntity(
      orderId = orderId,
      orderTimestamp = System.currentTimeMillis(),
      status = "Order Placed & Confirmed",
      statusCode = 1,
      totalAmount = totalAmount,
      itemCount = cartItemsWithProduct.sumOf { it.cartItem.quantity },
      itemsSummary = summary,
      shippingName = shippingName,
      shippingAddress = shippingAddress,
      shippingCity = shippingCity,
      shippingZip = shippingZip,
      shippingPhone = shippingPhone,
      paymentMethod = paymentMethod,
      courierPartner = "EcoCourier Green Dispatch",
      courierDriverName = "Leo Martinez",
      courierPhone = "+1 (555) 849-2041",
      currentLocationDesc = "Order received by Artisan Studio. Preparing handcrafting tools.",
      etaMinutes = 45,
      trackingProgressPercent = 0.1f
    )

    // Deduct stock in inventory
    cartItemsWithProduct.forEach { item ->
      val updatedStock = (item.product.stockQuantity - item.cartItem.quantity).coerceAtLeast(0)
      productDao.updateStock(item.product.id, updatedStock)

      // If stock drops below threshold, trigger inventory alert
      if (updatedStock <= 3) {
        notificationDao.insertNotification(
          NotificationEntity(
            title = "Low Stock Alert: ${item.product.title} ⚠️",
            body = "Stock level reduced to $updatedStock units after recent customer order $orderId.",
            type = "INVENTORY_ALERT"
          )
        )
      }
    }

    orderDao.insertOrder(newOrder)
    cartDao.clearCart()

    // Sync order to Firestore
    firestoreSync.syncOrderToFirestore(newOrder)

    // Send push notification
    notificationDao.insertNotification(
      NotificationEntity(
        title = "Order Confirmed #$orderId 🎉",
        body = "Thank you! Your artisan order of $${String.format("%.2f", totalAmount)} has been placed securely.",
        type = "PAYMENT_CONFIRMED",
        relatedOrderId = orderId
      )
    )

    return newOrder
  }

  suspend fun advanceOrderTracking(orderId: String) {
    val order = orderDao.getOrderById(orderId).firstOrNull() ?: return
    val nextCode = (order.statusCode % 5) + 1
    val (statusText, locationText, progress, eta) = when (nextCode) {
      1 -> Quad("Order Placed & Verified", "Artisan Studio received order", 0.15f, 50)
      2 -> Quad("Crafting in Studio ✨", "Artisan is handcrafting your item with care", 0.38f, 35)
      3 -> Quad("Quality & Eco-Packaging 📦", "Inspected, sealed, and gift wrapped in kraft box", 0.60f, 25)
      4 -> Quad("Out for Delivery 🚚", "Courier Leo is 2 stops away in your area", 0.85f, 10)
      else -> Quad("Delivered & Enjoyed 🏡", "Package safely handed to recipient at doorstep", 1.0f, 0)
    }

    orderDao.updateTrackingStatus(orderId, nextCode, statusText, progress, locationText, eta)
    firestoreSync.syncOrderStatusToFirestore(orderId, nextCode, statusText, progress, locationText, eta)

    // Send push notification for status update
    notificationDao.insertNotification(
      NotificationEntity(
        title = "Order Update #$orderId: $statusText",
        body = locationText,
        type = "ORDER_STATUS",
        relatedOrderId = orderId
      )
    )
  }

  suspend fun updateOrderStatus(
    orderId: String,
    statusCode: Int,
    statusText: String,
    progress: Float,
    locationText: String,
    eta: Int
  ) {
    orderDao.updateTrackingStatus(orderId, statusCode, statusText, progress, locationText, eta)
    firestoreSync.syncOrderStatusToFirestore(orderId, statusCode, statusText, progress, locationText, eta)
    notificationDao.insertNotification(
      NotificationEntity(
        title = "Order #$orderId: $statusText",
        body = locationText,
        type = "ORDER_STATUS",
        relatedOrderId = orderId
      )
    )
  }

  suspend fun submitReview(
    productId: Long,
    reviewerName: String,
    rating: Int,
    comment: String,
    craftQualityTag: String,
    imageUri: String?
  ) {
    val date = "Aug 18, 2026"
    val review = ReviewEntity(
      productId = productId,
      reviewerName = reviewerName.ifBlank { "Verified Artisan Supporter" },
      rating = rating.coerceIn(1, 5),
      comment = comment,
      craftQualityTag = craftQualityTag,
      imageUri = imageUri,
      dateFormatted = date,
      helpfulVotes = 1,
      isVerifiedPurchase = true
    )
    reviewDao.insertReview(review)

    // Recalculate average rating
    val reviews = reviewDao.getReviewsForProduct(productId).firstOrNull() ?: listOf(review)
    val avgRating = if (reviews.isNotEmpty()) reviews.map { it.rating }.average().toFloat() else rating.toFloat()
    productDao.updateRating(productId, String.format("%.1f", avgRating).toFloat())

    // Notification
    notificationDao.insertNotification(
      NotificationEntity(
        title = "Review Published! ⭐⭐⭐⭐⭐",
        body = "Thank you for sharing your experience and photo for the artisan community!",
        type = "ARTISAN_UPDATE"
      )
    )
  }

  suspend fun upvoteReview(reviewId: Long) {
    reviewDao.upvoteReview(reviewId)
  }

  // Inventory Studio management
  suspend fun updateProductStock(productId: Long, newStock: Int) {
    productDao.updateStock(productId, newStock.coerceAtLeast(0))
    firestoreSync.syncStockToFirestore(productId, newStock.coerceAtLeast(0))
    if (newStock <= 3) {
      notificationDao.insertNotification(
        NotificationEntity(
          title = "Stock Alert: Low Inventory Level",
          body = "Item #$productId has only $newStock units left in workshop stock.",
          type = "INVENTORY_ALERT"
        )
      )
    }
  }

  suspend fun addNewProduct(product: ProductEntity): Long {
    val id = productDao.insertProduct(product)
    val productWithId = product.copy(id = id)
    firestoreSync.syncProductToFirestore(productWithId)
    notificationDao.insertNotification(
      NotificationEntity(
        title = "New Artisan Craft Listed! 🏺",
        body = "${product.title} has been added to the catalog with initial stock of ${product.stockQuantity}.",
        type = "ARTISAN_UPDATE"
      )
    )
    return id
  }

  suspend fun updateProduct(product: ProductEntity) {
    productDao.updateProduct(product)
    firestoreSync.syncProductToFirestore(product)
  }

  suspend fun markNotificationRead(id: Long) {
    notificationDao.markAsRead(id)
  }

  suspend fun markAllNotificationsRead() {
    notificationDao.markAllAsRead()
  }

  suspend fun deleteNotification(id: Long) {
    notificationDao.deleteNotification(id)
  }

  suspend fun insertNotification(notification: NotificationEntity) {
    notificationDao.insertNotification(notification)
  }

  suspend fun findStudioUser(userIdOrEmail: String): StudioUserEntity? {
    return studioUserDao.findByUserIdOrEmail(userIdOrEmail.trim())
  }

  suspend fun loginStudioUser(userIdOrEmail: String, password: String): StudioUserEntity? {
    val user = studioUserDao.findByUserIdOrEmail(userIdOrEmail.trim())
    return if (user != null && user.passwordHash == password) user else null
  }

  suspend fun registerStudioUser(user: StudioUserEntity): Pair<Boolean, String> {
    val existing = studioUserDao.findByUserIdOrEmail(user.studioUserId.trim())
    if (existing != null) {
      return Pair(false, "Studio User ID '${user.studioUserId}' is already registered.")
    }
    val existingEmail = studioUserDao.findByEmail(user.email.trim())
    if (existingEmail != null) {
      return Pair(false, "Email '${user.email}' is already associated with an artisan studio.")
    }
    studioUserDao.insertUser(user)
    notificationDao.insertNotification(
      NotificationEntity(
        title = "Artisan Studio Registered! 🏺",
        body = "Welcome ${user.studioName} to the Artisan Craft creator network.",
        type = "ARTISAN_UPDATE"
      )
    )
    return Pair(true, "Registration successful!")
  }

  suspend fun resetStudioPassword(userIdOrEmail: String, newPassword: String): Pair<Boolean, String> {
    val user = studioUserDao.findByUserIdOrEmail(userIdOrEmail.trim())
      ?: return Pair(false, "No studio account found with ID or Email '$userIdOrEmail'.")
    val rows = studioUserDao.updatePassword(user.studioUserId, newPassword)
    if (rows > 0) {
      notificationDao.insertNotification(
        NotificationEntity(
          title = "Studio Password Reset 🔒",
          body = "Security credentials updated for Studio ID #${user.studioUserId}.",
          type = "ARTISAN_UPDATE"
        )
      )
      return Pair(true, "Password updated successfully!")
    }
    return Pair(false, "Unable to reset password. Please try again.")
  }

  // --- CUSTOMER USER METHODS ---

  suspend fun findCustomer(idOrEmailOrPhone: String): CustomerUserEntity? {
    return customerUserDao.findByIdOrEmailOrPhone(idOrEmailOrPhone.trim())
  }

  suspend fun loginCustomer(idOrEmailOrPhone: String, password: String): CustomerUserEntity? {
    val customer = customerUserDao.findByIdOrEmailOrPhone(idOrEmailOrPhone.trim())
    return if (customer != null && customer.passwordHash == password) customer else null
  }

  suspend fun registerCustomer(customer: CustomerUserEntity): Pair<Boolean, String> {
    val existing = customerUserDao.findByIdOrEmailOrPhone(customer.email.trim())
    if (existing != null) {
      return Pair(false, "An account with email '${customer.email}' already exists.")
    }
    val existingPhone = customerUserDao.findByIdOrEmailOrPhone(customer.phoneNumber.trim())
    if (existingPhone != null) {
      return Pair(false, "An account with phone number '${customer.phoneNumber}' already exists.")
    }
    customerUserDao.insertCustomer(customer)
    notificationDao.insertNotification(
      NotificationEntity(
        title = "Welcome to More Grocery! 🥦",
        body = "Hi ${customer.fullName}, your customer account is active with 100 bonus Club reward points!",
        type = "ORDER_STATUS"
      )
    )
    return Pair(true, "Customer account created successfully!")
  }

  suspend fun resetCustomerPassword(idOrEmailOrPhone: String, newPassword: String): Pair<Boolean, String> {
    val customer = customerUserDao.findByIdOrEmailOrPhone(idOrEmailOrPhone.trim())
      ?: return Pair(false, "No customer account found for '$idOrEmailOrPhone'.")
    val rows = customerUserDao.updatePassword(customer.userId, newPassword)
    if (rows > 0) {
      notificationDao.insertNotification(
        NotificationEntity(
          title = "Security Alert: Password Updated 🔑",
          body = "The password for ${customer.email} has been reset successfully.",
          type = "ORDER_STATUS"
        )
      )
      return Pair(true, "Password updated successfully!")
    }
    return Pair(false, "Unable to reset password. Please try again.")
  }

  suspend fun updateProductImage(id: Long, imageUri: String) {
    productDao.updateProductImage(id, imageUri)
  }

  suspend fun addProduct(product: ProductEntity): Long {
    return productDao.insertProduct(product)
  }

  suspend fun deleteProduct(id: Long) {
    productDao.deleteProduct(id)
  }

  suspend fun bulkRestockLowInventory(threshold: Int = 5, amount: Int = 10): Int {
    val count = productDao.bulkRestockLowInventory(threshold, amount)
    notificationDao.insertNotification(
      NotificationEntity(
        title = "Bulk Restock Completed 📦",
        body = "Restocked $count items with +$amount inventory units each.",
        type = "INVENTORY_ALERT"
      )
    )
    return count
  }

  suspend fun deleteOrder(orderId: String) {
    orderDao.deleteOrder(orderId)
  }

  suspend fun updateDriverInfo(orderId: String, driverName: String, driverPhone: String) {
    orderDao.updateDriverInfo(orderId, driverName, driverPhone)
    firestoreSync.syncDriverToFirestore(orderId, driverName, driverPhone)
  }

  suspend fun updateCustomerTierAndPoints(userId: String, tier: String, points: Int) {
    customerUserDao.updateCustomerTierAndPoints(userId, tier, points)
  }

  suspend fun deleteCustomer(userId: String) {
    customerUserDao.deleteCustomer(userId)
  }

  suspend fun updateCustomerProfile(customer: CustomerUserEntity) {
    customerUserDao.updateCustomer(customer)
  }
}

private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.ArtisanRepository
import com.example.data.local.CartItemWithProduct
import com.example.data.local.entities.CartItemEntity
import com.example.data.local.entities.NotificationEntity
import com.example.data.local.entities.CustomerUserEntity
import com.example.data.local.entities.OrderEntity
import com.example.data.local.entities.ProductEntity
import com.example.data.local.entities.ReviewEntity
import com.example.data.local.entities.StudioUserEntity
import com.example.ui.components.SupermarketReel
import com.example.ui.components.sampleSupermarketReels
import com.example.ui.components.reelGradientPresets
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class AppTab {
  HOME,
  DEALS,
  MY_LIST,
  INFO,
  ORDERS,
  CART,
  NOTIFICATIONS,
  SHOP,
  ACCOUNT
}

enum class PaymentMethodType {
  CREDIT_DEBIT_CARD,
  GOOGLE_PAY,
  UPI_INSTANT,
  CASH_ON_DELIVERY
}

enum class CustomerAuthMode {
  LOGIN,
  REGISTER,
  RESET_PASSWORD
}

enum class AdminAuthMode {
  LOGIN,
  REGISTER
}

typealias StudioAuthMode = CustomerAuthMode

class ArtisanViewModel(application: Application) : AndroidViewModel(application) {

  private val database = AppDatabase.getDatabase(application)
  val repository = ArtisanRepository(
    productDao = database.productDao(),
    cartDao = database.cartDao(),
    orderDao = database.orderDao(),
    reviewDao = database.reviewDao(),
    notificationDao = database.notificationDao(),
    studioUserDao = database.studioUserDao(),
    customerUserDao = database.customerUserDao()
  )

  // Navigation State
  private val _currentTab = MutableStateFlow(AppTab.HOME)
  val currentTab: StateFlow<AppTab> = _currentTab.asStateFlow()

  private val _selectedProductId = MutableStateFlow<Long?>(null)
  val selectedProductId: StateFlow<Long?> = _selectedProductId.asStateFlow()

  private val _selectedOrderId = MutableStateFlow<String?>(null)
  val selectedOrderId: StateFlow<String?> = _selectedOrderId.asStateFlow()

  // Search & Filter State
  val searchQuery = MutableStateFlow("")
  val selectedCategory = MutableStateFlow("All")
  val selectedSort = MutableStateFlow("Featured") // "Featured", "Price: Low-High", "Price: High-Low", "Highest Rated"
  val inStockOnly = MutableStateFlow(false)

  // Live Heads-Up Push Notification
  private val _headsUpNotification = MutableStateFlow<NotificationEntity?>(null)
  val headsUpNotification: StateFlow<NotificationEntity?> = _headsUpNotification.asStateFlow()

  // Products from Room
  val products: StateFlow<List<ProductEntity>> = repository.allProducts
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  // Filtered Products
  val filteredProducts: StateFlow<List<ProductEntity>> = combine(
    products,
    searchQuery,
    selectedCategory,
    selectedSort,
    inStockOnly
  ) { list, query, cat, sort, stockOnly ->
    var result = list

    if (query.isNotBlank()) {
      result = result.filter {
        it.title.contains(query, ignoreCase = true) ||
          it.artisanName.contains(query, ignoreCase = true) ||
          it.description.contains(query, ignoreCase = true) ||
          it.materials.contains(query, ignoreCase = true)
      }
    }

    if (cat != "All") {
      result = result.filter { it.category.equals(cat, ignoreCase = true) }
    }

    if (stockOnly) {
      result = result.filter { it.stockQuantity > 0 }
    }

    when (sort) {
      "Price: Low-High" -> result.sortedBy { it.price }
      "Price: High-Low" -> result.sortedByDescending { it.price }
      "Highest Rated" -> result.sortedByDescending { it.rating }
      else -> result.sortedWith(compareByDescending<ProductEntity> { it.isFeatured }.thenByDescending { it.rating })
    }
  }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  // Cart & Combined details
  val rawCartItems: StateFlow<List<CartItemEntity>> = repository.cartItems
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val cartWithProducts: StateFlow<List<CartItemWithProduct>> = combine(
    rawCartItems,
    products
  ) { cart, prodList ->
    val prodMap = prodList.associateBy { it.id }
    cart.mapNotNull { item ->
      prodMap[item.productId]?.let { prod ->
        CartItemWithProduct(cartItem = item, product = prod)
      }
    }
  }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  // Promo Code State
  val promoCodeInput = MutableStateFlow("")
  val appliedPromoDiscount = MutableStateFlow(0.0) // percentage e.g. 0.10
  val promoMessage = MutableStateFlow<String?>(null)

  // Orders
  val orders: StateFlow<List<OrderEntity>> = repository.allOrders
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  // Notifications
  val notifications: StateFlow<List<NotificationEntity>> = repository.allNotifications
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val unreadNotificationCount: StateFlow<Int> = repository.unreadNotificationsCount
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

  // Low Stock
  val lowStockProducts: StateFlow<List<ProductEntity>> = repository.lowStockProducts
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  // Checkout State
  val checkoutName = MutableStateFlow("Keerthi Vicky")
  val checkoutAddress = MutableStateFlow("742 Evergreen Terrace, Apt 4B")
  val checkoutCity = MutableStateFlow("Portland, OR")
  val checkoutZip = MutableStateFlow("97201")
  val checkoutPhone = MutableStateFlow("+1 (555) 492-3810")
  val selectedPaymentMethod = MutableStateFlow(PaymentMethodType.CREDIT_DEBIT_CARD)

  // Card Input Details
  val cardNumber = MutableStateFlow("4242 •••• •••• 4242")
  val cardHolder = MutableStateFlow("KEERTHI VICKY")
  val cardExpiry = MutableStateFlow("08/28")
  val cardCvv = MutableStateFlow("883")

  // 3DS OTP Verification Dialog
  val showOtpModal = MutableStateFlow(false)
  val otpCodeInput = MutableStateFlow("739201")
  val isProcessingPayment = MutableStateFlow(false)
  val orderSuccessDialog = MutableStateFlow<OrderEntity?>(null)

  // Review Submission Modal State
  val reviewRating = MutableStateFlow(5)
  val reviewComment = MutableStateFlow("")
  val reviewTag = MutableStateFlow("Exceptional Craftsmanship")
  val reviewImageAttachments = MutableStateFlow<List<String>>(emptyList()) // sample image keys or URIs
  val isWritingReview = MutableStateFlow(false)

  // Lightbox Photo Viewer
  val activePhotoZoom = MutableStateFlow<String?>(null)

  // Customer User Authentication State
  val loggedInCustomer = MutableStateFlow<CustomerUserEntity?>(null)
  val custAuthMode = MutableStateFlow(CustomerAuthMode.LOGIN)

  val custLoginInput = MutableStateFlow("keerthi.vicky@example.com")
  val custPasswordInput = MutableStateFlow("password123")
  val custRegFullName = MutableStateFlow("Keerthi Vicky")
  val custRegEmail = MutableStateFlow("keerthi.vicky@example.com")
  val custRegPhone = MutableStateFlow("+1 (555) 492-3810")
  val custRegAddress = MutableStateFlow("742 Evergreen Terrace, Apt 4B, Portland, OR 97201")
  val custRegPassword = MutableStateFlow("password123")
  val custRegConfirmPassword = MutableStateFlow("password123")

  // Reset Password State
  val custResetInput = MutableStateFlow("keerthi.vicky@example.com")
  val custResetOtp = MutableStateFlow("849201")
  val custResetNewPassword = MutableStateFlow("")
  val custResetConfirmPassword = MutableStateFlow("")
  val custResetStep = MutableStateFlow(1) // 1 = Request OTP, 2 = Set New Password

  val custAuthError = MutableStateFlow<String?>(null)
  val custAuthSuccess = MutableStateFlow<String?>(null)
  val isCustAuthLoading = MutableStateFlow(false)

  // Studio User Authentication State (Kept for background compatibility)
  val loggedInStudioUser = MutableStateFlow<StudioUserEntity?>(null)
  val authMode = MutableStateFlow(CustomerAuthMode.LOGIN)

  val authUserIdInput = MutableStateFlow("studio_elena")
  val authPasswordInput = MutableStateFlow("password123")
  val authStudioNameInput = MutableStateFlow("High Desert Clay Studio")
  val authArtisanNameInput = MutableStateFlow("Elena Rostova")
  val authEmailInput = MutableStateFlow("elena@artisanpottery.com")
  val authLocationInput = MutableStateFlow("Santa Fe, NM")
  val authSpecialtyInput = MutableStateFlow("Wheel-Thrown Ceramics & Stoneware")
  val authConfirmPasswordInput = MutableStateFlow("password123")

  // Reset Password State
  val authResetUserIdInput = MutableStateFlow("studio_elena")
  val authResetNewPasswordInput = MutableStateFlow("")
  val authResetConfirmPasswordInput = MutableStateFlow("")
  val authResetOtpInput = MutableStateFlow("849201")
  val authResetStep = MutableStateFlow(1)

  val authErrorMessage = MutableStateFlow<String?>(null)
  val authSuccessMessage = MutableStateFlow<String?>(null)
  val isAuthLoading = MutableStateFlow(false)

  init {
    viewModelScope.launch {
      repository.initializeSeedDataIfNeeded()
      // Auto-load default logged in customer if available
      val defaultCust = repository.findCustomer("keerthi.vicky@example.com")
      if (defaultCust != null) {
        loggedInCustomer.value = defaultCust
        checkoutName.value = defaultCust.fullName
        checkoutAddress.value = defaultCust.defaultAddress
        checkoutPhone.value = defaultCust.phoneNumber
      }
    }
  }

  // Category & Wishlist State
  val viewingCategory = MutableStateFlow<String?>(null)
  val savedWishlistIds = MutableStateFlow<Set<Long>>(setOf(1L, 5L, 8L, 12L))

  // Delivery Location State (matching top bar and side navigation drawer)
  val deliveryLocation = MutableStateFlow("Delivery to Tirupathur, Tirupathur, Ti...")
  val deliveryAddressFull = MutableStateFlow("Main Bazaar Road, Tirupathur, Tamil Nadu - 635601")
  val availableDeliveryLocations = listOf(
    "Tirupathur Town (Main Bazaar, Fort)",
    "Jolarpettai Junction & Railway Colony",
    "Natrampalli Town & Bus Stand",
    "Vaniyambadi Bypass & New Town",
    "Kandili & Adiyur Rural Express"
  )

  fun setDeliveryLocation(loc: String, address: String? = null) {
    deliveryLocation.value = loc
    if (!address.isNullOrBlank()) {
      deliveryAddressFull.value = address
    }
  }

  // Custom Category Images (categoryId -> imageUri)
  private val _categoryCustomImages = MutableStateFlow<Map<String, String>>(emptyMap())
  val categoryCustomImages: StateFlow<Map<String, String>> = _categoryCustomImages.asStateFlow()

  // User-added categories
  private val _customAddedCategories = MutableStateFlow<List<com.example.data.model.SupermarketCategory>>(emptyList())
  val customAddedCategories: StateFlow<List<com.example.data.model.SupermarketCategory>> = _customAddedCategories.asStateFlow()

  // Combined Live Categories Flow
  val allSupermarketCategories: StateFlow<List<com.example.data.model.SupermarketCategory>> = combine(
    _categoryCustomImages,
    _customAddedCategories
  ) { customImages, addedCats ->
    val baseList = com.example.data.model.SupermarketCategory.ALL_CATEGORIES.map { cat ->
      val overrideImage = customImages[cat.id]
      if (overrideImage != null) cat.copy(customImageUri = overrideImage) else cat
    }
    baseList + addedCats.map { cat ->
      val overrideImage = customImages[cat.id] ?: cat.customImageUri
      cat.copy(customImageUri = overrideImage)
    }
  }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), com.example.data.model.SupermarketCategory.ALL_CATEGORIES)

  fun updateCategoryImage(categoryId: String, imageUri: String) {
    val map = _categoryCustomImages.value.toMutableMap()
    map[categoryId] = imageUri
    _categoryCustomImages.value = map
    triggerHeadsUpNotification("Category Image Updated 📸", "Image saved for category '$categoryId'.")
  }

  fun addNewCategory(title: String, subtitle: String, imageUri: String? = null, emoji: String = "🛒") {
    val id = title.trim()
    val newCat = com.example.data.model.SupermarketCategory(
      id = id,
      title = title.trim(),
      subtitles = subtitle.ifBlank { "Groceries & Daily Essentials" },
      gradientColors = listOf(androidx.compose.ui.graphics.Color(0xFFF0FDF4), androidx.compose.ui.graphics.Color(0xFFBBF7D0)),
      accentColor = androidx.compose.ui.graphics.Color(0xFF16A34A),
      iconEmoji = emoji,
      customImageUri = imageUri
    )
    _customAddedCategories.value = _customAddedCategories.value + newCat
    triggerHeadsUpNotification("Category Added ✨", "Created new category '$title'.")
  }

  fun updateProductImage(productId: Long, imageUri: String) {
    viewModelScope.launch {
      repository.updateProductImage(productId, imageUri)
      triggerHeadsUpNotification("Product Image Updated 📸", "Photo attached successfully.")
    }
  }

  fun addNewProduct(product: ProductEntity) {
    viewModelScope.launch {
      repository.addProduct(product)
      triggerHeadsUpNotification("Item Added ✨", "${product.title} added to catalog.")
    }
  }

  fun openCategory(categoryName: String) {
    viewingCategory.value = categoryName
    selectedCategory.value = categoryName
    _currentTab.value = AppTab.HOME
  }

  fun closeCategory() {
    viewingCategory.value = null
    selectedCategory.value = "All"
  }

  fun toggleWishlist(productId: Long) {
    val current = savedWishlistIds.value
    if (current.contains(productId)) {
      savedWishlistIds.value = current - productId
      triggerHeadsUpNotification("Removed from Wishlist", "Item removed from your saved list.")
    } else {
      savedWishlistIds.value = current + productId
      triggerHeadsUpNotification("Saved to Wishlist ❤️", "Item added to your saved grocery list.")
    }
  }

  fun setTab(tab: AppTab) {
    val normalizedTab = when (tab) {
      AppTab.SHOP -> AppTab.HOME
      AppTab.ACCOUNT -> AppTab.INFO
      else -> tab
    }
    _currentTab.value = normalizedTab
    if (normalizedTab != AppTab.HOME) {
      _selectedProductId.value = null
    }
  }

  fun selectProduct(id: Long?) {
    _selectedProductId.value = id
  }

  fun selectOrder(orderId: String?) {
    _selectedOrderId.value = orderId
  }

  fun addToCart(productId: Long, qty: Int = 1, note: String = "", engraving: String = "") {
    viewModelScope.launch {
      repository.addToCart(productId, qty, note, engraving)
      triggerHeadsUpNotification("Added to Artisan Cart 🏺", "Item added. Check out whenever you are ready!")
    }
  }

  fun updateCartQty(cartItemId: Long, newQty: Int) {
    viewModelScope.launch {
      repository.updateCartQuantity(cartItemId, newQty)
    }
  }

  fun removeCartItem(cartItemId: Long) {
    viewModelScope.launch {
      repository.removeFromCart(cartItemId)
    }
  }

  fun clearCart() {
    viewModelScope.launch {
      repository.clearCart()
    }
  }

  fun applyPromoCode() {
    val code = promoCodeInput.value.trim().uppercase()
    if (code == "HANDMADE10" || code == "ARTISAN10") {
      appliedPromoDiscount.value = 0.10
      promoMessage.value = "10% Artisan Discount Applied!"
    } else if (code == "FREESHIP") {
      appliedPromoDiscount.value = 0.05
      promoMessage.value = "Free Express Shipping Applied!"
    } else {
      promoMessage.value = "Invalid promo code. Try 'HANDMADE10'"
    }
  }

  fun startCheckoutPayment() {
    if (selectedPaymentMethod.value == PaymentMethodType.CREDIT_DEBIT_CARD) {
      showOtpModal.value = true
    } else {
      confirmAndPlaceOrder()
    }
  }

  fun confirmAndPlaceOrder() {
    viewModelScope.launch {
      isProcessingPayment.value = true
      showOtpModal.value = false

      val cartItems = cartWithProducts.value
      val subtotal = cartItems.sumOf { it.product.price * it.cartItem.quantity }
      val discountAmount = subtotal * appliedPromoDiscount.value
      val shippingCost = if (subtotal > 50.0) 0.0 else 4.99
      val total = (subtotal - discountAmount + shippingCost).coerceAtLeast(0.0)

      val paymentLabel = when (selectedPaymentMethod.value) {
        PaymentMethodType.CREDIT_DEBIT_CARD -> "Visa Card ending in •••• ${cardNumber.value.takeLast(4)}"
        PaymentMethodType.GOOGLE_PAY -> "Google Pay Instant Verified"
        PaymentMethodType.UPI_INSTANT -> "UPI / Instant NetBanking"
        PaymentMethodType.CASH_ON_DELIVERY -> "Cash on Delivery (Artisan Verified)"
      }

      val order = repository.placeOrder(
        shippingName = checkoutName.value,
        shippingAddress = checkoutAddress.value,
        shippingCity = checkoutCity.value,
        shippingZip = checkoutZip.value,
        shippingPhone = checkoutPhone.value,
        paymentMethod = paymentLabel,
        cartItemsWithProduct = cartItems,
        totalAmount = total
      )

      isProcessingPayment.value = false
      orderSuccessDialog.value = order
      _selectedOrderId.value = order.orderId
      triggerHeadsUpNotification(
        "Order Confirmed #${order.orderId} 🌟",
        "Your payment was securely verified. Real-time artisan tracking is live!"
      )
    }
  }

  fun advanceOrderTracking(orderId: String) {
    viewModelScope.launch {
      repository.advanceOrderTracking(orderId)
      triggerHeadsUpNotification("Tracking Updated #$orderId", "New status dispatched from artisan logistics.")
    }
  }

  fun submitReview(productId: Long) {
    viewModelScope.launch {
      val attachedPhoto = reviewImageAttachments.value.firstOrNull() ?: "sample_review_photo"
      repository.submitReview(
        productId = productId,
        reviewerName = "Keerthi Vicky",
        rating = reviewRating.value,
        comment = reviewComment.value.ifBlank { "Absolutely stunning craftsmanship. Surpassed all expectations!" },
        craftQualityTag = reviewTag.value,
        imageUri = attachedPhoto
      )
      isWritingReview.value = false
      reviewComment.value = ""
      reviewImageAttachments.value = emptyList()
      triggerHeadsUpNotification("Review Shared ⭐", "Thank you for supporting independent handmade artisans!")
    }
  }

  fun addReviewPhoto(photoKey: String) {
    reviewImageAttachments.value = reviewImageAttachments.value + photoKey
  }

  fun removeReviewPhoto(photoKey: String) {
    reviewImageAttachments.value = reviewImageAttachments.value.filter { it != photoKey }
  }

  fun upvoteReview(reviewId: Long) {
    viewModelScope.launch {
      repository.upvoteReview(reviewId)
    }
  }

  fun updateStock(productId: Long, newStock: Int) {
    viewModelScope.launch {
      repository.updateProductStock(productId, newStock)
    }
  }

  fun addNewHandmadeItem(
    title: String,
    artisan: String,
    location: String,
    category: String,
    price: Double,
    stock: Int,
    description: String,
    materials: String,
    dimensions: String,
    leadDays: Int,
    technique: String,
    themeKey: String,
    badge: String?
  ) {
    viewModelScope.launch {
      val product = ProductEntity(
        title = title,
        artisanName = artisan,
        artisanLocation = location,
        category = category,
        price = price,
        stockQuantity = stock,
        rating = 5.0f,
        reviewCount = 1,
        description = description,
        materials = materials,
        dimensions = dimensions,
        craftingTimeDays = leadDays,
        leadTimeDesc = "Handmade in small batch",
        craftTechnique = technique,
        isFeatured = false,
        imageThemeKey = themeKey,
        customBadge = badge,
        isLowStockAlert = stock <= 3
      )
      repository.addNewProduct(product)
      triggerHeadsUpNotification("New Craft Listed! 🏺", "$title added to studio inventory.")
    }
  }

  fun updateProduct(product: ProductEntity) {
    viewModelScope.launch {
      repository.updateProduct(product)
      triggerHeadsUpNotification("Inventory Updated 📦", "${product.title} updated in workshop stock.")
    }
  }

  fun markNotificationRead(id: Long) {
    viewModelScope.launch { repository.markNotificationRead(id) }
  }

  fun markAllNotificationsRead() {
    viewModelScope.launch { repository.markAllNotificationsRead() }
  }

  fun deleteNotification(id: Long) {
    viewModelScope.launch { repository.deleteNotification(id) }
  }

  fun triggerSimulatedPushNotification() {
    viewModelScope.launch {
      val samples = listOf(
        Pair("Kiln Firing in Progress! 🔥", "Artisan Elena is currently firing the clay glaze at 1200°C for Order #AC-98421"),
        Pair("Courier 2 Stops Away! 🚚", "Driver Leo is entering your neighborhood with your packaged artisan goods"),
        Pair("Rare Craft Restocked! 🌿", "Wild Lavender Soy Candle has 8 new batch units cured and ready to ship"),
        Pair("5-Star Review Verified! ⭐", "A buyer just uploaded 2 photos praising the hand-stitched leather journal")
      )
      val sample = samples.random()
      val notif = NotificationEntity(
        title = sample.first,
        body = sample.second,
        type = "ORDER_STATUS",
        relatedOrderId = "AC-98421"
      )
      repository.insertNotification(notif)
      _headsUpNotification.value = notif
    }
  }

  fun dismissHeadsUpNotification() {
    _headsUpNotification.value = null
  }

  // --- CUSTOMER USER AUTHENTICATION ACTIONS ---

  fun setCustomerAuthMode(mode: CustomerAuthMode) {
    custAuthMode.value = mode
    custAuthError.value = null
    custAuthSuccess.value = null
    custResetStep.value = 1
  }

  fun clearCustomerAuthMessages() {
    custAuthError.value = null
    custAuthSuccess.value = null
  }

  fun quickFillCustomerDemo(email: String, pass: String) {
    custLoginInput.value = email
    custPasswordInput.value = pass
    custResetInput.value = email
    custAuthError.value = null
  }

  fun loginCustomer() {
    val idOrEmail = custLoginInput.value.trim()
    val pwd = custPasswordInput.value
    if (idOrEmail.isBlank()) {
      custAuthError.value = "Please enter your email or phone number."
      return
    }
    if (pwd.isBlank()) {
      custAuthError.value = "Please enter your password."
      return
    }

    viewModelScope.launch {
      isCustAuthLoading.value = true
      custAuthError.value = null
      val customer = repository.loginCustomer(idOrEmail, pwd)
      isCustAuthLoading.value = false
      if (customer != null) {
        loggedInCustomer.value = customer
        checkoutName.value = customer.fullName
        checkoutAddress.value = customer.defaultAddress
        checkoutPhone.value = customer.phoneNumber
        custAuthSuccess.value = "Welcome back, ${customer.fullName}!"
        triggerHeadsUpNotification("Signed In 🥦", "Welcome back to More Grocery, ${customer.fullName}!")
      } else {
        custAuthError.value = "Invalid email/phone or password. Try 'keerthi.vicky@example.com' / 'password123'."
      }
    }
  }

  fun registerCustomer() {
    val name = custRegFullName.value.trim()
    val email = custRegEmail.value.trim()
    val phone = custRegPhone.value.trim()
    val addr = custRegAddress.value.trim()
    val pwd = custRegPassword.value
    val confirmPwd = custRegConfirmPassword.value

    if (name.isBlank()) {
      custAuthError.value = "Please enter your full name."
      return
    }
    if (!email.contains("@") || !email.contains(".")) {
      custAuthError.value = "Please enter a valid email address."
      return
    }
    if (phone.length < 7) {
      custAuthError.value = "Please enter a valid mobile phone number."
      return
    }
    if (pwd.length < 6) {
      custAuthError.value = "Password must be at least 6 characters."
      return
    }
    if (pwd != confirmPwd) {
      custAuthError.value = "Passwords do not match."
      return
    }

    viewModelScope.launch {
      isCustAuthLoading.value = true
      custAuthError.value = null
      val newCustomer = CustomerUserEntity(
        userId = email.replace("@", "_").replace(".", "_"),
        fullName = name,
        email = email,
        phoneNumber = phone,
        passwordHash = pwd,
        defaultAddress = addr.ifBlank { "Delivery Address" },
        membershipTier = "More Club Member",
        rewardPoints = 100
      )
      val result = repository.registerCustomer(newCustomer)
      isCustAuthLoading.value = false
      if (result.first) {
        loggedInCustomer.value = newCustomer
        checkoutName.value = newCustomer.fullName
        checkoutAddress.value = newCustomer.defaultAddress
        checkoutPhone.value = newCustomer.phoneNumber
        custAuthSuccess.value = "Account created with 100 Welcome Club Points!"
        triggerHeadsUpNotification("Welcome to More! 🎉", "Hi ${newCustomer.fullName}, your account is active.")
      } else {
        custAuthError.value = result.second
      }
    }
  }

  fun sendCustomerResetOtp() {
    val target = custResetInput.value.trim()
    if (target.isBlank()) {
      custAuthError.value = "Please enter your registered email or phone number."
      return
    }
    viewModelScope.launch {
      isCustAuthLoading.value = true
      custAuthError.value = null
      val cust = repository.findCustomer(target)
      isCustAuthLoading.value = false
      if (cust != null) {
        custResetStep.value = 2
        custAuthSuccess.value = "6-digit OTP code sent to ${cust.email}!"
        triggerHeadsUpNotification("Security OTP Sent 🔒", "Use OTP 849201 to reset password.")
      } else {
        custAuthError.value = "No customer account found for '$target'."
      }
    }
  }

  fun verifyAndResetCustomerPassword() {
    val target = custResetInput.value.trim()
    val otp = custResetOtp.value.trim()
    val newPwd = custResetNewPassword.value
    val confirmPwd = custResetConfirmPassword.value

    if (otp.length < 4) {
      custAuthError.value = "Please enter the 6-digit OTP verification code."
      return
    }
    if (newPwd.length < 6) {
      custAuthError.value = "New password must be at least 6 characters."
      return
    }
    if (newPwd != confirmPwd) {
      custAuthError.value = "Passwords do not match."
      return
    }

    viewModelScope.launch {
      isCustAuthLoading.value = true
      custAuthError.value = null
      val result = repository.resetCustomerPassword(target, newPwd)
      isCustAuthLoading.value = false
      if (result.first) {
        custAuthSuccess.value = "Password updated! Please sign in with your new password."
        custPasswordInput.value = newPwd
        custLoginInput.value = target
        custAuthMode.value = CustomerAuthMode.LOGIN
        custResetStep.value = 1
        triggerHeadsUpNotification("Password Reset 🔑", "Your account password was updated.")
      } else {
        custAuthError.value = result.second
      }
    }
  }

  fun logoutCustomer() {
    loggedInCustomer.value = null
    custAuthSuccess.value = null
    custAuthError.value = null
    custAuthMode.value = CustomerAuthMode.LOGIN
    triggerHeadsUpNotification("Signed Out", "You have logged out of your More account.")
  }

  fun updateCustomerDeliveryAddress(newAddress: String) {
    val current = loggedInCustomer.value ?: return
    viewModelScope.launch {
      val updated = current.copy(defaultAddress = newAddress)
      repository.updateCustomerProfile(updated)
      loggedInCustomer.value = updated
      checkoutAddress.value = newAddress
      triggerHeadsUpNotification("Address Updated 📍", "Default delivery address updated.")
    }
  }

  // --- STUDIO AUTHENTICATION ACTIONS (Compatibility) ---

  fun setAuthMode(mode: StudioAuthMode) {
    authMode.value = mode
    authErrorMessage.value = null
    authSuccessMessage.value = null
    authResetStep.value = 1
  }

  fun clearAuthMessages() {
    authErrorMessage.value = null
    authSuccessMessage.value = null
  }

  fun quickFillDemoAccount(userId: String, pass: String) {
    authUserIdInput.value = userId
    authPasswordInput.value = pass
    authResetUserIdInput.value = userId
    authErrorMessage.value = null
  }

  fun loginStudio() {
    val uid = authUserIdInput.value.trim()
    val pwd = authPasswordInput.value
    if (uid.isBlank()) {
      authErrorMessage.value = "Please enter your Studio User ID or Email."
      return
    }
    if (pwd.isBlank()) {
      authErrorMessage.value = "Please enter your password."
      return
    }

    viewModelScope.launch {
      isAuthLoading.value = true
      authErrorMessage.value = null
      val user = repository.loginStudioUser(uid, pwd)
      isAuthLoading.value = false
      if (user != null) {
        loggedInStudioUser.value = user
        authSuccessMessage.value = "Welcome back, ${user.artisanName}!"
        triggerHeadsUpNotification("Studio Authenticated 🏺", "Signed in as ${user.studioName}")
      } else {
        authErrorMessage.value = "Invalid Studio User ID or password. Try 'studio_elena' / 'password123'."
      }
    }
  }

  fun registerStudio() {
    val uid = authUserIdInput.value.trim()
    val sName = authStudioNameInput.value.trim()
    val aName = authArtisanNameInput.value.trim()
    val email = authEmailInput.value.trim()
    val loc = authLocationInput.value.trim()
    val spec = authSpecialtyInput.value.trim()
    val pwd = authPasswordInput.value
    val confirmPwd = authConfirmPasswordInput.value

    if (uid.length < 3) {
      authErrorMessage.value = "Studio User ID must be at least 3 characters."
      return
    }
    if (sName.isBlank()) {
      authErrorMessage.value = "Please enter your Studio or Brand Name."
      return
    }
    if (aName.isBlank()) {
      authErrorMessage.value = "Please enter the lead Artisan Name."
      return
    }
    if (!email.contains("@") || !email.contains(".")) {
      authErrorMessage.value = "Please enter a valid email address."
      return
    }
    if (pwd.length < 6) {
      authErrorMessage.value = "Password must be at least 6 characters."
      return
    }
    if (pwd != confirmPwd) {
      authErrorMessage.value = "Passwords do not match."
      return
    }

    viewModelScope.launch {
      isAuthLoading.value = true
      authErrorMessage.value = null
      val newUser = StudioUserEntity(
        studioUserId = uid,
        studioName = sName,
        artisanName = aName,
        email = email,
        passwordHash = pwd,
        location = loc.ifBlank { "United States" },
        craftSpecialty = spec.ifBlank { "Handmade Crafts" }
      )
      val result = repository.registerStudioUser(newUser)
      isAuthLoading.value = false
      if (result.first) {
        loggedInStudioUser.value = newUser
        authSuccessMessage.value = "Studio successfully registered!"
        triggerHeadsUpNotification("Welcome Creator! 🎉", "${newUser.studioName} registered.")
      } else {
        authErrorMessage.value = result.second
      }
    }
  }

  fun sendPasswordResetOtp() {
    val uid = authResetUserIdInput.value.trim()
    if (uid.isBlank()) {
      authErrorMessage.value = "Please enter your Studio User ID or registered email."
      return
    }
    viewModelScope.launch {
      isAuthLoading.value = true
      authErrorMessage.value = null
      val user = repository.findStudioUser(uid)
      isAuthLoading.value = false
      if (user != null) {
        authResetStep.value = 2
        authSuccessMessage.value = "Verification code sent to ${user.email}!"
        triggerHeadsUpNotification("Security OTP Sent 🔒", "Use verification code 849201 to reset password.")
      } else {
        authErrorMessage.value = "No artisan account found matching '$uid'."
      }
    }
  }

  fun verifyAndResetPassword() {
    val uid = authResetUserIdInput.value.trim()
    val otp = authResetOtpInput.value.trim()
    val newPwd = authResetNewPasswordInput.value
    val confirmPwd = authResetConfirmPasswordInput.value

    if (otp.length < 4) {
      authErrorMessage.value = "Please enter the 6-digit OTP verification code."
      return
    }
    if (newPwd.length < 6) {
      authErrorMessage.value = "New password must be at least 6 characters."
      return
    }
    if (newPwd != confirmPwd) {
      authErrorMessage.value = "Passwords do not match."
      return
    }

    viewModelScope.launch {
      isAuthLoading.value = true
      authErrorMessage.value = null
      val result = repository.resetStudioPassword(uid, newPwd)
      isAuthLoading.value = false
      if (result.first) {
        authSuccessMessage.value = "Password reset successfully! Please sign in with your new password."
        authPasswordInput.value = newPwd
        authUserIdInput.value = uid
        authMode.value = StudioAuthMode.LOGIN
        authResetStep.value = 1
        triggerHeadsUpNotification("Password Updated 🔑", "Studio credentials reset completed.")
      } else {
        authErrorMessage.value = result.second
      }
    }
  }

  fun logoutStudio() {
    loggedInStudioUser.value = null
    authSuccessMessage.value = null
    authErrorMessage.value = null
    authMode.value = StudioAuthMode.LOGIN
    triggerHeadsUpNotification("Studio Signed Out", "You have signed out of Artisan Studio.")
  }

  fun triggerHeadsUpNotification(title: String, body: String) {
    _headsUpNotification.value = NotificationEntity(
      title = title,
      body = body,
      type = "ORDER_STATUS"
    )
  }

  // --- ADMIN / STORE MANAGEMENT DASHBOARD STATE & ACTIONS ---

  val isAdminMode = MutableStateFlow(false)
  val adminActiveTab = MutableStateFlow(0) // 0: Products, 1: Orders, 2: Customers, 3: Alerts/Broadcast, 4: Analytics

  // Admin Product Form State
  val adminEditingProductId = MutableStateFlow<Long?>(null)
  val adminProductTitle = MutableStateFlow("")
  val adminProductCategory = MutableStateFlow("Fresh Produce")
  val adminProductPrice = MutableStateFlow("14.99")
  val adminProductOriginalPrice = MutableStateFlow("19.99")
  val adminProductStock = MutableStateFlow("25")
  val adminProductArtisan = MutableStateFlow("Green Valley Organic Farm")
  val adminProductOrigin = MutableStateFlow("Watsonville, CA")
  val adminProductDesc = MutableStateFlow("Freshly harvested organic seasonal produce sourced directly from sustainable local farms.")
  val adminProductStory = MutableStateFlow("Hand-selected and inspected for peak crispness, flavor, and natural nutrients.")
  val adminProductImageUrl = MutableStateFlow("https://images.unsplash.com/photo-1610348725531-843dff563e2c?auto=format&fit=crop&w=600&q=80")
  val adminProductTags = MutableStateFlow("Organic, Fresh, FarmDirect, GlutenFree")
  val adminProductImageThemeKey = MutableStateFlow("pottery_mug")
  val adminProductMaterials = MutableStateFlow("100% Organic Farm Fresh")
  val adminProductDimensions = MutableStateFlow("Standard Pack")
  val adminProductCraftTechnique = MutableStateFlow("Hand Harvested & Inspected")
  val adminProductFeatured = MutableStateFlow(false)
  val adminProductCustomImageUri = MutableStateFlow<String?>(null)
  val adminProductFormMessage = MutableStateFlow<String?>(null)

  // Store Reels & Daily Deals (Instagram Stories)
  val storeReels = MutableStateFlow<List<SupermarketReel>>(sampleSupermarketReels)

  // Admin Reel Form State
  val adminReelEditingId = MutableStateFlow<String?>(null)
  val adminReelTitle = MutableStateFlow("")
  val adminReelSubtitle = MutableStateFlow("")
  val adminReelEmoji = MutableStateFlow("🛒")
  val adminReelOfferText = MutableStateFlow("FLAT 20% OFF")
  val adminReelCategory = MutableStateFlow("Dairy")
  val adminReelProductTitle = MutableStateFlow("")
  val adminReelProductPrice = MutableStateFlow("99.0")
  val adminReelProductOriginalPrice = MutableStateFlow("149.0")
  val adminReelGradientIndex = MutableStateFlow(0)
  val adminReelCustomImageUri = MutableStateFlow<String?>(null)
  val adminReelFormMessage = MutableStateFlow<String?>(null)

  // Admin Broadcast Alert Form State
  val adminBroadcastTitle = MutableStateFlow("⚡ Weekend Supermarket Flash Sale!")
  val adminBroadcastBody = MutableStateFlow("Enjoy flat 20% off all organic dairy & farm fresh vegetables with code FRESH20.")
  val adminBroadcastType = MutableStateFlow("PROMO")

  val showAdminLoginDialog = MutableStateFlow(false)
  val adminLoginError = MutableStateFlow<String?>(null)

  // Full Admin Authentication Page State
  val isAdminAuthScreenVisible = MutableStateFlow(false)
  val adminAuthMode = MutableStateFlow(AdminAuthMode.LOGIN)
  val adminLoginEmail = MutableStateFlow("")
  val adminLoginPassword = MutableStateFlow("")
  val adminLoginPasscode = MutableStateFlow("")

  val adminRegFullName = MutableStateFlow("")
  val adminRegEmail = MutableStateFlow("")
  val adminRegRole = MutableStateFlow("Store Manager")
  val adminRegPassword = MutableStateFlow("")
  val adminRegConfirmPassword = MutableStateFlow("")
  val adminRegSecretCode = MutableStateFlow("")

  val adminAuthErrorMessage = MutableStateFlow<String?>(null)
  val adminAuthSuccessMessage = MutableStateFlow<String?>(null)
  val isAdminAuthLoading = MutableStateFlow(false)

  fun openAdminAuthScreen(mode: AdminAuthMode = AdminAuthMode.LOGIN) {
    adminAuthMode.value = mode
    adminAuthErrorMessage.value = null
    adminAuthSuccessMessage.value = null
    isAdminAuthScreenVisible.value = true
  }

  fun closeAdminAuthScreen() {
    isAdminAuthScreenVisible.value = false
    adminAuthErrorMessage.value = null
    adminAuthSuccessMessage.value = null
  }

  fun setAdminAuthMode(mode: AdminAuthMode) {
    adminAuthMode.value = mode
    adminAuthErrorMessage.value = null
    adminAuthSuccessMessage.value = null
  }

  fun loginAdmin() {
    val email = adminLoginEmail.value.trim()
    val pwd = adminLoginPassword.value
    val code = adminLoginPasscode.value.trim()

    if (code.isBlank() && pwd.isBlank()) {
      adminAuthErrorMessage.value = "Please enter your password and Admin Secret Code."
      return
    }

    if (code != "1229") {
      adminAuthErrorMessage.value = "Invalid Admin Secret Code. Access denied."
      return
    }

    viewModelScope.launch {
      isAdminAuthLoading.value = true
      adminAuthErrorMessage.value = null
      kotlinx.coroutines.delay(350)
      isAdminAuthLoading.value = false
      isAdminMode.value = true
      isAdminAuthScreenVisible.value = false
      showAdminLoginDialog.value = false
      triggerHeadsUpNotification("Admin Logged In 🛡️", "Store management & editor dashboard unlocked.")
    }
  }

  fun registerAdmin() {
    val name = adminRegFullName.value.trim()
    val email = adminRegEmail.value.trim()
    val role = adminRegRole.value.trim()
    val pwd = adminRegPassword.value
    val confirmPwd = adminRegConfirmPassword.value
    val secretCode = adminRegSecretCode.value.trim()

    if (name.isBlank()) {
      adminAuthErrorMessage.value = "Please enter Admin Full Name."
      return
    }
    if (email.isBlank() || !email.contains("@")) {
      adminAuthErrorMessage.value = "Please enter a valid work email address."
      return
    }
    if (pwd.length < 6) {
      adminAuthErrorMessage.value = "Password must be at least 6 characters."
      return
    }
    if (pwd != confirmPwd) {
      adminAuthErrorMessage.value = "Passwords do not match."
      return
    }
    if (secretCode != "1229") {
      adminAuthErrorMessage.value = "Invalid Secret Registration Code. Unauthorized registration rejected."
      return
    }

    viewModelScope.launch {
      isAdminAuthLoading.value = true
      adminAuthErrorMessage.value = null
      kotlinx.coroutines.delay(400)
      isAdminAuthLoading.value = false
      isAdminMode.value = true
      isAdminAuthScreenVisible.value = false
      showAdminLoginDialog.value = false
      triggerHeadsUpNotification("Admin Registered 🎉", "Welcome $name ($role) to Store Management.")
    }
  }

  fun requestAdminAccess() {
    adminLoginError.value = null
    openAdminAuthScreen(AdminAuthMode.LOGIN)
  }

  fun dismissAdminLoginDialog() {
    showAdminLoginDialog.value = false
    adminLoginError.value = null
  }

  fun verifyAndLoginAdmin(enteredPasscode: String): Boolean {
    val cleanCode = enteredPasscode.trim()
    if (cleanCode == "1229") {
      isAdminMode.value = true
      showAdminLoginDialog.value = false
      adminLoginError.value = null
      triggerHeadsUpNotification("Admin Access Granted 🛠️", "Store management & editor dashboard unlocked.")
      return true
    } else {
      adminLoginError.value = "Incorrect security passcode. Access denied."
      return false
    }
  }

  fun toggleAdminMode(enabled: Boolean) {
    isAdminMode.value = enabled
    if (enabled) {
      triggerHeadsUpNotification("Admin Mode Active 🛠️", "Store management & editor dashboard open.")
    }
  }

  fun setAdminActiveTab(index: Int) {
    adminActiveTab.value = index
  }

  fun openProductEditor(product: ProductEntity?) {
    if (product != null) {
      adminEditingProductId.value = product.id
      adminProductTitle.value = product.title
      adminProductCategory.value = product.category
      adminProductPrice.value = product.price.toString()
      adminProductOriginalPrice.value = product.originalPrice?.toString() ?: ""
      adminProductStock.value = product.stockQuantity.toString()
      adminProductArtisan.value = product.artisanName
      adminProductOrigin.value = product.artisanLocation
      adminProductDesc.value = product.description
      adminProductMaterials.value = product.materials
      adminProductDimensions.value = product.dimensions
      adminProductCraftTechnique.value = product.craftTechnique
      adminProductImageThemeKey.value = product.imageThemeKey
      adminProductFeatured.value = product.isFeatured
      adminProductCustomImageUri.value = product.customImageUri
    } else {
      adminEditingProductId.value = null
      adminProductTitle.value = ""
      adminProductCategory.value = "Fresh Produce"
      adminProductPrice.value = "14.99"
      adminProductOriginalPrice.value = "19.99"
      adminProductStock.value = "20"
      adminProductArtisan.value = "Green Valley Organic Farm"
      adminProductOrigin.value = "Watsonville, CA"
      adminProductDesc.value = "Freshly harvested organic seasonal produce sourced directly from sustainable local farms."
      adminProductMaterials.value = "100% Organic Farm Fresh"
      adminProductDimensions.value = "Standard Pack"
      adminProductCraftTechnique.value = "Hand Harvested & Inspected"
      adminProductImageThemeKey.value = "pottery_mug"
      adminProductFeatured.value = false
      adminProductCustomImageUri.value = null
    }
    adminProductFormMessage.value = null
  }

  fun saveProductFromAdmin(): Boolean {
    val title = adminProductTitle.value.trim()
    val cat = adminProductCategory.value.trim()
    val priceVal = adminProductPrice.value.toDoubleOrNull()
    val origPriceVal = adminProductOriginalPrice.value.toDoubleOrNull()
    val stockVal = adminProductStock.value.toIntOrNull() ?: 0
    val artisan = adminProductArtisan.value.trim()
    val origin = adminProductOrigin.value.trim()
    val desc = adminProductDesc.value.trim()
    val materials = adminProductMaterials.value.trim()
    val dimensions = adminProductDimensions.value.trim()
    val craftTechnique = adminProductCraftTechnique.value.trim()
    val themeKey = adminProductImageThemeKey.value.trim()
    val featured = adminProductFeatured.value
    val customImage = adminProductCustomImageUri.value

    if (title.isBlank()) {
      adminProductFormMessage.value = "Product title cannot be empty."
      return false
    }
    if (priceVal == null || priceVal <= 0.0) {
      adminProductFormMessage.value = "Please enter a valid product price."
      return false
    }

    viewModelScope.launch {
      val editingId = adminEditingProductId.value
      if (editingId != null) {
        val existing = repository.getProductById(editingId).firstOrNull()
        val updated = ProductEntity(
          id = editingId,
          title = title,
          category = cat,
          price = priceVal,
          originalPrice = origPriceVal,
          stockQuantity = stockVal,
          artisanName = artisan.ifBlank { "More Farm Partner" },
          artisanLocation = origin.ifBlank { "Local Farm" },
          description = desc.ifBlank { "Fresh grocery catalog item." },
          materials = materials.ifBlank { "Organic Farm Fresh" },
          dimensions = dimensions.ifBlank { "Standard Pack" },
          craftingTimeDays = 1,
          leadTimeDesc = "1-2 days delivery",
          craftTechnique = craftTechnique.ifBlank { "Hand Harvested" },
          isFeatured = featured,
          imageThemeKey = themeKey.ifBlank { "pottery_mug" },
          customBadge = if (featured) "FEATURED" else null,
          isLowStockAlert = stockVal <= 3,
          rating = existing?.rating ?: 4.8f,
          reviewCount = existing?.reviewCount ?: 12,
          customImageUri = customImage
        )
        repository.updateProduct(updated)
        triggerHeadsUpNotification("Product Updated ✏️", "Saved changes for '$title'.")
      } else {
        val newProduct = ProductEntity(
          title = title,
          category = cat,
          price = priceVal,
          originalPrice = origPriceVal,
          stockQuantity = stockVal,
          artisanName = artisan.ifBlank { "More Farm Partner" },
          artisanLocation = origin.ifBlank { "Local Farm" },
          description = desc.ifBlank { "Fresh grocery catalog item." },
          materials = materials.ifBlank { "Organic Farm Fresh" },
          dimensions = dimensions.ifBlank { "Standard Pack" },
          craftingTimeDays = 1,
          leadTimeDesc = "1-2 days delivery",
          craftTechnique = craftTechnique.ifBlank { "Hand Harvested" },
          isFeatured = featured,
          imageThemeKey = themeKey.ifBlank { "pottery_mug" },
          customBadge = if (featured) "NEW ARRIVAL" else null,
          isLowStockAlert = stockVal <= 3,
          rating = 5.0f,
          reviewCount = 1,
          customImageUri = customImage
        )
        repository.addNewProduct(newProduct)
        triggerHeadsUpNotification("Product Added ✨", "Created new catalog item '$title'.")
      }
    }
    return true
  }

  fun deleteProductAdmin(productId: Long, title: String) {
    viewModelScope.launch {
      repository.deleteProduct(productId)
      triggerHeadsUpNotification("Product Deleted 🗑️", "Removed '$title' from catalog.")
    }
  }

  fun bulkRestockLowInventory(threshold: Int = 5, amount: Int = 10) {
    viewModelScope.launch {
      val count = repository.bulkRestockLowInventory(threshold, amount)
      triggerHeadsUpNotification("Bulk Restock 📦", "Restocked $count items with +$amount units.")
    }
  }

  fun updateOrderStatusAdmin(orderId: String, statusCode: Int, status: String, progress: Float, location: String, eta: Int) {
    viewModelScope.launch {
      repository.updateOrderStatus(orderId, statusCode, status, progress, location, eta)
      triggerHeadsUpNotification("Order #$orderId Updated 🚚", "Status set to '$status'.")
    }
  }

  fun updateOrderDriverAdmin(orderId: String, driverName: String, driverPhone: String) {
    viewModelScope.launch {
      repository.updateDriverInfo(orderId, driverName, driverPhone)
      triggerHeadsUpNotification("Courier Assigned 🛵", "$driverName assigned to order #$orderId.")
    }
  }

  fun deleteOrderAdmin(orderId: String) {
    viewModelScope.launch {
      repository.deleteOrder(orderId)
      triggerHeadsUpNotification("Order Cancelled ❌", "Order #$orderId removed.")
    }
  }

  fun broadcastAdminNotification() {
    val title = adminBroadcastTitle.value.trim()
    val body = adminBroadcastBody.value.trim()
    val type = adminBroadcastType.value
    if (title.isBlank() || body.isBlank()) return

    viewModelScope.launch {
      val notif = NotificationEntity(
        title = title,
        body = body,
        type = if (type == "PROMO") "PROMO" else "ANNOUNCEMENT"
      )
      repository.insertNotification(notif)
      _headsUpNotification.value = notif
    }
  }

  fun updateCustomerTierAndPointsAdmin(userId: String, tier: String, points: Int) {
    viewModelScope.launch {
      repository.updateCustomerTierAndPoints(userId, tier, points)
      triggerHeadsUpNotification("Customer Updated 👑", "Updated loyalty points to $points and tier to $tier.")
    }
  }

  fun deleteCustomerAdmin(userId: String) {
    viewModelScope.launch {
      repository.deleteCustomer(userId)
      triggerHeadsUpNotification("Customer Removed 👤", "User ID $userId removed.")
    }
  }

  // --- STORE REELS ADMIN MANAGEMENT ---

  fun openReelEditor(reel: SupermarketReel? = null) {
    if (reel != null) {
      adminReelEditingId.value = reel.id
      adminReelTitle.value = reel.title
      adminReelSubtitle.value = reel.subtitle
      adminReelEmoji.value = reel.emoji
      adminReelOfferText.value = reel.offerText
      adminReelCategory.value = reel.category
      adminReelProductTitle.value = reel.productTitle
      val priceFmt = if (reel.productPrice % 1.0 == 0.0) "${reel.productPrice.toInt()}" else reel.productPrice.toString()
      val origFmt = if (reel.productOriginalPrice % 1.0 == 0.0) "${reel.productOriginalPrice.toInt()}" else reel.productOriginalPrice.toString()
      adminReelProductPrice.value = priceFmt
      adminReelProductOriginalPrice.value = origFmt
      adminReelCustomImageUri.value = reel.customImageUri
      val presetIdx = reelGradientPresets.indexOfFirst { it.colors == reel.bgGradient }.coerceAtLeast(0)
      adminReelGradientIndex.value = presetIdx
    } else {
      adminReelEditingId.value = null
      adminReelTitle.value = ""
      adminReelSubtitle.value = ""
      adminReelEmoji.value = "🛒"
      adminReelOfferText.value = "FLAT 20% OFF"
      adminReelCategory.value = "Dairy"
      adminReelProductTitle.value = ""
      adminReelProductPrice.value = "99.0"
      adminReelProductOriginalPrice.value = "149.0"
      adminReelCustomImageUri.value = null
      adminReelGradientIndex.value = 0
    }
    adminReelFormMessage.value = null
  }

  fun saveReelFromAdmin(): Boolean {
    val title = adminReelTitle.value.trim()
    val subtitle = adminReelSubtitle.value.trim()
    val emoji = adminReelEmoji.value.trim().ifBlank { "🛒" }
    val offer = adminReelOfferText.value.trim().ifBlank { "SPECIAL DEAL" }
    val cat = adminReelCategory.value.trim().ifBlank { "Grocery" }
    val prodTitle = adminReelProductTitle.value.trim()
    val price = adminReelProductPrice.value.toDoubleOrNull() ?: 49.0
    val origPrice = adminReelProductOriginalPrice.value.toDoubleOrNull() ?: (price * 1.25)
    val customImage = adminReelCustomImageUri.value
    val gradientIdx = adminReelGradientIndex.value.coerceIn(0, reelGradientPresets.lastIndex)
    val selectedGradient = reelGradientPresets[gradientIdx].colors

    if (title.isBlank()) {
      adminReelFormMessage.value = "Please enter a Reel headline/title."
      return false
    }
    if (prodTitle.isBlank()) {
      adminReelFormMessage.value = "Please enter the featured product title."
      return false
    }

    val editingId = adminReelEditingId.value
    val currentList = storeReels.value.toMutableList()

    if (editingId != null) {
      val index = currentList.indexOfFirst { it.id == editingId }
      val updatedReel = SupermarketReel(
        id = editingId,
        title = title,
        subtitle = subtitle.ifBlank { "Special deal live at Nethaji Supermarket" },
        emoji = emoji,
        offerText = offer,
        bgGradient = selectedGradient,
        productTitle = prodTitle,
        productPrice = price,
        productOriginalPrice = origPrice,
        category = cat,
        customImageUri = customImage
      )
      if (index >= 0) {
        currentList[index] = updatedReel
      } else {
        currentList.add(0, updatedReel)
      }
      triggerHeadsUpNotification("Reel Updated 🎬", "\"$title\" updated in active stories feed.")
    } else {
      val newId = "reel_${System.currentTimeMillis()}"
      val newReel = SupermarketReel(
        id = newId,
        title = title,
        subtitle = subtitle.ifBlank { "Special deal live at Nethaji Supermarket" },
        emoji = emoji,
        offerText = offer,
        bgGradient = selectedGradient,
        productTitle = prodTitle,
        productPrice = price,
        productOriginalPrice = origPrice,
        category = cat,
        customImageUri = customImage
      )
      currentList.add(0, newReel)
      triggerHeadsUpNotification("New Reel Posted! 🚀", "\"$title\" is now live on the storefront story bar.")
    }

    storeReels.value = currentList
    return true
  }

  fun deleteReelFromAdmin(reelId: String) {
    val currentList = storeReels.value.toMutableList()
    currentList.removeAll { it.id == reelId }
    storeReels.value = currentList
    triggerHeadsUpNotification("Reel Deleted 🗑️", "Reel removed from storefront feed.")
  }

  fun resetReelsToDefault() {
    storeReels.value = sampleSupermarketReels
    triggerHeadsUpNotification("Reels Reset 🔄", "Reset to original 5 store deal stories.")
  }
}

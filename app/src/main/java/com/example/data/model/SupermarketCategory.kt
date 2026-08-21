package com.example.data.model

import androidx.compose.ui.graphics.Color

data class SupermarketCategory(
  val id: String,
  val title: String,
  val subtitles: String,
  val gradientColors: List<Color>,
  val accentColor: Color,
  val iconEmoji: String = "🛒",
  val bannerTag: String? = null,
  val customImageUri: String? = null
) {
  companion object {
    val ALL_CATEGORIES = listOf(
      SupermarketCategory(
        id = "Bakery",
        title = "Bakery",
        subtitles = "Bread & Jam, Cakes",
        gradientColors = listOf(Color(0xFFFFF7ED), Color(0xFFFFEDD5)),
        accentColor = Color(0xFFC2410C),
        iconEmoji = "🍞"
      ),
      SupermarketCategory(
        id = "Snacks",
        title = "Snacks",
        subtitles = "Cookies & Biscuits, Crunchy Snacks, Chocolates & Can...",
        gradientColors = listOf(Color(0xFFFEF3C7), Color(0xFFFDE68A)),
        accentColor = Color(0xFFD97706),
        iconEmoji = "🍿"
      ),
      SupermarketCategory(
        id = "Beverages",
        title = "Beverages",
        subtitles = "Drinks, Health Drinks, Coffee, Tea",
        gradientColors = listOf(Color(0xFFFEE2E2), Color(0xFFFECACA)),
        accentColor = Color(0xFFDC2626),
        iconEmoji = "☕"
      ),
      SupermarketCategory(
        id = "Dairy Products",
        title = "Dairy Products",
        subtitles = "Milk & Curd, Ghee, Cheese & Butter, Paneer",
        gradientColors = listOf(Color(0xFFE0F2FE), Color(0xFFBAE6FD)),
        accentColor = Color(0xFF0284C7),
        iconEmoji = "🥛"
      ),
      SupermarketCategory(
        id = "Baby Care",
        title = "Baby Care",
        subtitles = "Cerelac, Baby Food, Diapers & Wipes",
        gradientColors = listOf(Color(0xFFFCE7F3), Color(0xFFFBCFE8)),
        accentColor = Color(0xFFDB2777),
        iconEmoji = "🍼"
      ),
      SupermarketCategory(
        id = "Breakfast & Cereals",
        title = "Breakfast & Cereals",
        subtitles = "Kellogg's Cornflakes, Oats, Muesli",
        gradientColors = listOf(Color(0xFFFEF9C3), Color(0xFFFEF08A)),
        accentColor = Color(0xFFCA8A04),
        iconEmoji = "🥣"
      ),
      SupermarketCategory(
        id = "Pantry Staples",
        title = "Pantry Staples",
        subtitles = "Atta, Rice, Dal, Pulses & Oil",
        gradientColors = listOf(Color(0xFFECFDF5), Color(0xFFA7F3D0)),
        accentColor = Color(0xFF059669),
        iconEmoji = "🌾"
      ),
      SupermarketCategory(
        id = "Fresh Produce",
        title = "Fresh Produce",
        subtitles = "Fresh Fruits, Vegetables, Greens, Herbs",
        gradientColors = listOf(Color(0xFFF0FDF4), Color(0xFFBBF7D0)),
        accentColor = Color(0xFF16A34A),
        iconEmoji = "🥦"
      ),
      SupermarketCategory(
        id = "Personal Care",
        title = "Personal Care",
        subtitles = "Accessories, Shampoo, Mops & Brooms",
        gradientColors = listOf(Color(0xFFF3E8FF), Color(0xFFE9D5FF)),
        accentColor = Color(0xFF9333EA),
        iconEmoji = "🧴"
      ),
      SupermarketCategory(
        id = "Gourmet & Spices",
        title = "Gourmet & Spices",
        subtitles = "Artisan Masalas, Whole Spices, Honey & Dry Fruits",
        gradientColors = listOf(Color(0xFFFFFBEB), Color(0xFFFDE68A)),
        accentColor = Color(0xFFB45309),
        iconEmoji = "✨"
      )
    )
  }
}

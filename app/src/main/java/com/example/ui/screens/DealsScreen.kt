package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.ArtisanViewModel
import com.example.ui.theme.SandBackground
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun DealsScreen(
  viewModel: ArtisanViewModel,
  onProductClick: (Long) -> Unit,
  modifier: Modifier = Modifier
) {
  val products by viewModel.products.collectAsState()
  val dealsProducts = products.filter { it.originalPrice != null && it.originalPrice > it.price }

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(SandBackground)
  ) {
    // Top Green Header
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .background(Color(0xFF135E35))
        .padding(horizontal = 20.dp, vertical = 16.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Icon(
        imageVector = Icons.Default.LocalOffer,
        contentDescription = "Deals",
        tint = Color(0xFFFDE047),
        modifier = Modifier.size(24.dp)
      )
      Spacer(modifier = Modifier.size(10.dp))
      Column {
        Text(
          text = "Vadamalai Super Saver Deals",
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
          color = Color.White
        )
        Text(
          text = "Up to 25% OFF on groceries, pantry & snacks",
          style = MaterialTheme.typography.bodySmall,
          color = Color(0xFFD1FAE5)
        )
      }
    }

    // Banner
    Card(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      shape = RoundedCornerShape(14.dp),
      colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF3C7)),
      elevation = CardDefaults.cardElevation(2.dp)
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .background(Brush.horizontalGradient(listOf(Color(0xFFFFFBEB), Color(0xFFFDE68A))))
          .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(text = "🔥", fontSize = 28.sp)
        Spacer(modifier = Modifier.size(12.dp))
        Column {
          Text(
            text = "Flash Weekend Discounts Active",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = Color(0xFF92400E)
          )
          Text(
            text = "Special markdowns applied automatically at checkout.",
            fontSize = 11.5.sp,
            color = Color(0xFF78350F)
          )
        }
      }
    }

    val rawCartItems by viewModel.rawCartItems.collectAsState()

    LazyVerticalGrid(
      columns = GridCells.Fixed(2),
      contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 90.dp),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
      modifier = Modifier.fillMaxSize()
    ) {
      items(dealsProducts, key = { it.id }) { product ->
        val cartItem = rawCartItems.find { it.productId == product.id }
        ProductCard(
          product = product,
          currentCartQty = cartItem?.quantity ?: 0,
          onClick = { onProductClick(product.id) },
          onAddToCart = { viewModel.addToCart(product.id, 1) },
          onIncreaseQty = {
            if (cartItem != null) {
              viewModel.updateCartQty(cartItem.id, cartItem.quantity + 1)
            } else {
              viewModel.addToCart(product.id, 1)
            }
          },
          onDecreaseQty = {
            if (cartItem != null) {
              if (cartItem.quantity > 1) {
                viewModel.updateCartQty(cartItem.id, cartItem.quantity - 1)
              } else {
                viewModel.removeCartItem(cartItem.id)
              }
            }
          }
        )
      }
    }
  }
}

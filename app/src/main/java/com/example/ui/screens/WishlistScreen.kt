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
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.ArtisanViewModel
import com.example.ui.theme.SageSecondary
import com.example.ui.theme.SandBackground
import com.example.ui.theme.TerracottaPrimary
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun WishlistScreen(
  viewModel: ArtisanViewModel,
  onProductClick: (Long) -> Unit,
  modifier: Modifier = Modifier
) {
  val products by viewModel.products.collectAsState()
  val wishlistIds by viewModel.savedWishlistIds.collectAsState()

  val wishlistProducts = products.filter { wishlistIds.contains(it.id) }

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(SandBackground)
  ) {
    // Header
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .background(Color(0xFF135E35))
        .padding(horizontal = 20.dp, vertical = 16.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Icon(
        imageVector = Icons.Default.Favorite,
        contentDescription = "My List",
        tint = Color(0xFFFF5252),
        modifier = Modifier.size(24.dp)
      )
      Spacer(modifier = Modifier.size(10.dp))
      Column {
        Text(
          text = "My Saved List",
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
          color = Color.White
        )
        Text(
          text = "${wishlistProducts.size} items saved for quick reorder",
          style = MaterialTheme.typography.bodySmall,
          color = Color(0xFFD1FAE5)
        )
      }
    }

    val rawCartItems by viewModel.rawCartItems.collectAsState()

    if (wishlistProducts.isEmpty()) {
      Box(
        modifier = Modifier
          .fillMaxSize()
          .padding(32.dp),
        contentAlignment = Alignment.Center
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Text(text = "🛒", fontSize = 48.sp)
          Spacer(modifier = Modifier.height(12.dp))
          Text(
            text = "Your Wishlist is Empty",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
          )
          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = "Save your daily grocery essentials with the heart icon for easy one-tap checkout.",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
            modifier = Modifier.padding(horizontal = 16.dp)
          )
        }
      }
    } else {
      LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
      ) {
        items(wishlistProducts, key = { it.id }) { product ->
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
}

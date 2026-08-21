package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.CartItemWithProduct
import com.example.ui.AppTab
import com.example.ui.ArtisanViewModel
import com.example.ui.components.SupermarketProductIllustration
import com.example.ui.theme.SageSecondary
import com.example.ui.theme.SandBorder
import com.example.ui.theme.SandSurface
import com.example.ui.theme.SandSurfaceVariant
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

private val HeaderGreen = Color(0xFF135E35)
private val GroceryGreen = Color(0xFF00875A)
private val CoralAccent = Color(0xFFEF4444)

@Composable
fun CartScreen(
  viewModel: ArtisanViewModel,
  onProceedToCheckout: () -> Unit,
  modifier: Modifier = Modifier
) {
  val cartItemsWithProducts by viewModel.cartWithProducts.collectAsState()
  val promoCodeInput by viewModel.promoCodeInput.collectAsState()
  val appliedDiscount by viewModel.appliedPromoDiscount.collectAsState()
  val promoMessage by viewModel.promoMessage.collectAsState()

  val subtotal = cartItemsWithProducts.sumOf { it.product.price * it.cartItem.quantity }
  val discountAmount = subtotal * appliedDiscount
  val isFreeShipping = subtotal >= 299.0
  val shippingCost = if (cartItemsWithProducts.isEmpty() || isFreeShipping) 0.0 else 30.00
  val total = (subtotal - discountAmount + shippingCost).coerceAtLeast(0.0)

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
  ) {
    // Header
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .background(HeaderGreen)
        .padding(horizontal = 16.dp, vertical = 14.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column {
        Text(
          text = "Vadamalai Grocery Cart",
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
          color = Color.White
        )
        Text(
          text = "${cartItemsWithProducts.sumOf { it.cartItem.quantity }} grocery items in basket",
          style = MaterialTheme.typography.bodySmall,
          color = Color(0xFFD1FAE5)
        )
      }

      if (cartItemsWithProducts.isNotEmpty()) {
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = CoralAccent,
          modifier = Modifier.clickable { viewModel.clearCart() }
        ) {
          Text(
            text = "Clear Basket",
            style = MaterialTheme.typography.labelSmall,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
          )
        }
      }
    }

    if (cartItemsWithProducts.isEmpty()) {
      Box(
        modifier = Modifier
          .weight(1f)
          .fillMaxWidth()
          .padding(32.dp),
        contentAlignment = Alignment.Center
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Box(
            modifier = Modifier
              .size(80.dp)
              .clip(CircleShape)
              .background(Color(0xFFE8F5E9)),
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = Icons.Default.ShoppingCart,
              contentDescription = null,
              tint = GroceryGreen,
              modifier = Modifier.size(40.dp)
            )
          }
          Spacer(modifier = Modifier.height(16.dp))
          Text(
            text = "Your grocery basket is empty",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
          )
          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = "Add fresh produce, snacks, bakery, and dairy essentials to get started.",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
          )
          Spacer(modifier = Modifier.height(16.dp))
          Button(
            onClick = { viewModel.setTab(AppTab.HOME) },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = GroceryGreen)
          ) {
            Text("Shop Supermarket Categories", fontWeight = FontWeight.Bold)
          }
        }
      }
    } else {
      LazyColumn(
        modifier = Modifier
          .weight(1f)
          .fillMaxWidth(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = 16.dp)
      ) {
        // Items list
        items(cartItemsWithProducts, key = { it.cartItem.id }) { item ->
          CartItemRow(
            item = item,
            onIncrease = { viewModel.updateCartQty(item.cartItem.id, item.cartItem.quantity + 1) },
            onDecrease = { viewModel.updateCartQty(item.cartItem.id, item.cartItem.quantity - 1) },
            onDelete = { viewModel.removeCartItem(item.cartItem.id) }
          )
        }

        // Free Delivery Banner
        item {
          Card(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 16.dp, vertical = 6.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = SandSurfaceVariant)
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(Icons.Default.LocalShipping, contentDescription = null, tint = GroceryGreen, modifier = Modifier.size(20.dp))
              Spacer(modifier = Modifier.width(8.dp))
              Column {
                val remainingForFree = (299.0 - subtotal).coerceAtLeast(0.0)
                Text(
                  text = if (isFreeShipping) "🌿 Free Express 15-Min Delivery Unlocked!" else "Add ₹${if (remainingForFree % 1.0 == 0.0) remainingForFree.toInt() else String.format("%.2f", remainingForFree)} more for FREE Delivery",
                  style = MaterialTheme.typography.labelMedium,
                  fontWeight = FontWeight.Bold,
                  color = if (isFreeShipping) SuccessGreen else TextPrimary
                )
                Text(
                  text = "Hygienic temperature-controlled delivery to your doorstep",
                  style = MaterialTheme.typography.bodySmall,
                  fontSize = 11.sp,
                  color = TextSecondary
                )
              }
            }
          }
        }

        // Promo code box
        item {
          Card(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 16.dp, vertical = 6.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = SandSurface)
          ) {
            Column(modifier = Modifier.padding(12.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
              ) {
                OutlinedTextField(
                  value = promoCodeInput,
                  onValueChange = { viewModel.promoCodeInput.value = it },
                  placeholder = { Text("Coupon Code (e.g. VADAMALAI10)", fontSize = 12.sp) },
                  modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .testTag("promo_input"),
                  shape = RoundedCornerShape(10.dp),
                  colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GroceryGreen,
                    unfocusedBorderColor = SandBorder
                  ),
                  singleLine = true
                )
                Spacer(modifier = Modifier.width(8.dp))
                Button(
                  onClick = { viewModel.applyPromoCode() },
                  shape = RoundedCornerShape(10.dp),
                  colors = ButtonDefaults.buttonColors(containerColor = GroceryGreen),
                  modifier = Modifier.height(48.dp)
                ) {
                  Text("Apply", fontWeight = FontWeight.Bold)
                }
              }

              if (!promoMessage.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                  text = promoMessage ?: "",
                  style = MaterialTheme.typography.labelSmall,
                  color = if (appliedDiscount > 0) SuccessGreen else CoralAccent,
                  fontWeight = FontWeight.SemiBold
                )
              }
            }
          }
        }

        // Bill Summary
        item {
          Card(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 16.dp, vertical = 6.dp),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = SandSurface),
            elevation = CardDefaults.cardElevation(1.dp)
          ) {
            Column(modifier = Modifier.padding(16.dp)) {
              Text(
                text = "Bill Details",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
              )
              Spacer(modifier = Modifier.height(10.dp))

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Text("Item Total", color = TextSecondary, fontSize = 14.sp)
                Text("₹${if (subtotal % 1.0 == 0.0) subtotal.toInt() else String.format("%.2f", subtotal)}", fontWeight = FontWeight.SemiBold, color = TextPrimary)
              }

              if (appliedDiscount > 0) {
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween
                ) {
                  Text("Coupon Discount (${(appliedDiscount * 100).toInt()}%)", color = SuccessGreen, fontSize = 14.sp)
                  Text("-₹${String.format("%.2f", discountAmount)}", fontWeight = FontWeight.SemiBold, color = SuccessGreen)
                }
              }

              Spacer(modifier = Modifier.height(6.dp))
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Text("Delivery Fee", color = TextSecondary, fontSize = 14.sp)
                Text(
                  text = if (isFreeShipping) "FREE" else "₹30.00",
                  fontWeight = FontWeight.SemiBold,
                  color = if (isFreeShipping) SuccessGreen else TextPrimary
                )
              }

              Spacer(modifier = Modifier.height(12.dp))
              Box(
                modifier = Modifier
                  .fillMaxWidth()
                  .height(1.dp)
                  .background(SandBorder)
              )
              Spacer(modifier = Modifier.height(12.dp))

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Text("To Pay", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = TextPrimary)
                Text(
                  text = "₹${if (total % 1.0 == 0.0) total.toInt() else String.format("%.2f", total)}",
                  style = MaterialTheme.typography.titleMedium,
                  fontWeight = FontWeight.Bold,
                  color = GroceryGreen
                )
              }
            }
          }
        }
      }

      // Sticky Checkout Button
      Surface(
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 12.dp,
        color = SandSurface
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
          Button(
            onClick = onProceedToCheckout,
            modifier = Modifier
              .fillMaxWidth()
              .height(50.dp)
              .testTag("checkout_cta_btn"),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = GroceryGreen)
          ) {
            Icon(Icons.Default.Lock, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "Proceed to Checkout • ₹${if (total % 1.0 == 0.0) total.toInt() else String.format("%.2f", total)}",
              fontWeight = FontWeight.Bold,
              fontSize = 15.sp
            )
          }
        }
      }
    }
  }
}

@Composable
fun CartItemRow(
  item: CartItemWithProduct,
  onIncrease: () -> Unit,
  onDecrease: () -> Unit,
  onDelete: () -> Unit,
  modifier: Modifier = Modifier
) {
  Card(
    modifier = modifier
      .fillMaxWidth()
      .padding(horizontal = 16.dp, vertical = 6.dp),
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    elevation = CardDefaults.cardElevation(1.dp)
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      // Product Illustration / Custom Image Thumbnail
      Box(
        modifier = Modifier
          .size(76.dp)
          .clip(RoundedCornerShape(10.dp))
          .background(Color(0xFFF8FAFC))
      ) {
        if (!item.product.customImageUri.isNullOrBlank()) {
          if (item.product.customImageUri.startsWith("theme://")) {
            val key = item.product.customImageUri.removePrefix("theme://")
            SupermarketProductIllustration(
              themeKey = key,
              modifier = Modifier.fillMaxSize().padding(4.dp)
            )
          } else {
            coil.compose.AsyncImage(
              model = item.product.customImageUri,
              contentDescription = item.product.title,
              contentScale = androidx.compose.ui.layout.ContentScale.Fit,
              modifier = Modifier.fillMaxSize().padding(4.dp)
            )
          }
        } else {
          SupermarketProductIllustration(
            themeKey = item.product.imageThemeKey,
            modifier = Modifier.fillMaxSize()
          )
        }
      }

      Spacer(modifier = Modifier.width(12.dp))

      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = item.product.title,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = TextPrimary,
          maxLines = 1
        )
        Text(
          text = item.product.dimensions,
          color = Color(0xFF64748B),
          fontSize = 12.sp
        )
        val unitPrice = item.product.price
        Text(
          text = "₹${if (unitPrice % 1.0 == 0.0) unitPrice.toInt() else String.format("%.2f", unitPrice)} each",
          style = MaterialTheme.typography.bodySmall,
          color = GroceryGreen,
          fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        // Stepper
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Row(
            modifier = Modifier
              .clip(RoundedCornerShape(8.dp))
              .background(Color(0xFFF1F5F9))
              .padding(horizontal = 4.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            IconButton(onClick = onDecrease, modifier = Modifier.size(24.dp)) {
              Icon(Icons.Default.Remove, contentDescription = "Decrease", tint = TextPrimary, modifier = Modifier.size(14.dp))
            }
            Text(
              text = "${item.cartItem.quantity}",
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(horizontal = 6.dp)
            )
            IconButton(onClick = onIncrease, modifier = Modifier.size(24.dp)) {
              Icon(Icons.Default.Add, contentDescription = "Increase", tint = TextPrimary, modifier = Modifier.size(14.dp))
            }
          }

          IconButton(onClick = onDelete, modifier = Modifier.size(28.dp)) {
            Icon(Icons.Default.DeleteOutline, contentDescription = "Remove", tint = TextMuted, modifier = Modifier.size(18.dp))
          }
        }
      }
    }
  }
}

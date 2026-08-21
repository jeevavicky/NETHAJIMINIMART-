package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.LocalAtm
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.ui.AppTab
import com.example.ui.ArtisanViewModel
import com.example.ui.PaymentMethodType
import com.example.ui.components.SecurityBadgeRow
import com.example.ui.theme.AmberTertiary
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageSecondary
import com.example.ui.theme.SandBorder
import com.example.ui.theme.SandSurface
import com.example.ui.theme.SandSurfaceVariant
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer
import com.example.ui.theme.TerracottaContainer
import com.example.ui.theme.TerracottaDark
import com.example.ui.theme.TerracottaPrimary
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
  viewModel: ArtisanViewModel,
  onBack: () -> Unit,
  onOrderSuccessViewTracking: (String) -> Unit,
  modifier: Modifier = Modifier
) {
  val cartItemsWithProducts by viewModel.cartWithProducts.collectAsState()
  val appliedDiscount by viewModel.appliedPromoDiscount.collectAsState()
  val selectedPaymentMethod by viewModel.selectedPaymentMethod.collectAsState()

  val checkoutName by viewModel.checkoutName.collectAsState()
  val checkoutAddress by viewModel.checkoutAddress.collectAsState()
  val checkoutCity by viewModel.checkoutCity.collectAsState()
  val checkoutZip by viewModel.checkoutZip.collectAsState()
  val checkoutPhone by viewModel.checkoutPhone.collectAsState()

  val cardNumber by viewModel.cardNumber.collectAsState()
  val cardHolder by viewModel.cardHolder.collectAsState()
  val cardExpiry by viewModel.cardExpiry.collectAsState()
  val cardCvv by viewModel.cardCvv.collectAsState()

  val showOtpModal by viewModel.showOtpModal.collectAsState()
  val otpCodeInput by viewModel.otpCodeInput.collectAsState()
  val isProcessingPayment by viewModel.isProcessingPayment.collectAsState()
  val orderSuccessDialog by viewModel.orderSuccessDialog.collectAsState()

  val subtotal = cartItemsWithProducts.sumOf { it.product.price * it.cartItem.quantity }
  val discountAmount = subtotal * appliedDiscount
  val isFreeShipping = subtotal > 50.0
  val shippingCost = if (cartItemsWithProducts.isEmpty() || isFreeShipping) 0.0 else 4.99
  val total = (subtotal - discountAmount + shippingCost).coerceAtLeast(0.0)

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Lock, contentDescription = "SSL Encrypted", tint = TerracottaPrimary, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Secure Checkout Gateway", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
          }
        },
        navigationIcon = {
          IconButton(onClick = onBack, modifier = Modifier.testTag("checkout_back_btn")) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextPrimary)
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = SandSurface)
      )
    },
    bottomBar = {
      Surface(
        modifier = Modifier
          .fillMaxWidth()
          .background(SandSurface),
        shadowElevation = 8.dp,
        color = SandSurface
      ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
          Button(
            onClick = { viewModel.startCheckoutPayment() },
            enabled = !isProcessingPayment && cartItemsWithProducts.isNotEmpty(),
            modifier = Modifier
              .fillMaxWidth()
              .height(52.dp)
              .testTag("pay_securely_cta"),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
          ) {
            if (isProcessingPayment) {
              CircularProgressIndicator(color = Color.White, modifier = Modifier.size(22.dp), strokeWidth = 2.dp)
              Spacer(modifier = Modifier.width(10.dp))
              Text("Securing Payment...", fontWeight = FontWeight.Bold)
            } else {
              Icon(Icons.Default.Lock, contentDescription = null, modifier = Modifier.size(18.dp))
              Spacer(modifier = Modifier.width(8.dp))
              val totalFormatted = if (total % 1.0 == 0.0) "${total.toInt()}" else String.format("%.2f", total)
              Text(
                text = "Pay ₹$totalFormatted & Place Order",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
              )
            }
          }
        }
      }
    }
  ) { paddingValues ->
    LazyColumn(
      modifier = modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background)
        .padding(paddingValues),
      contentPadding = androidx.compose.foundation.layout.PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 24.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      // Trust Banner
      item {
        SecurityBadgeRow()
      }

      // STEP 1: Delivery Address Form
      item {
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = SandSurface)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = "1. Delivery Details",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
              )
              Surface(shape = RoundedCornerShape(6.dp), color = SageContainer) {
                Text(
                  text = "Home Delivery",
                  style = MaterialTheme.typography.labelSmall,
                  color = SageSecondary,
                  fontWeight = FontWeight.Bold,
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
              }
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
              value = checkoutName,
              onValueChange = { viewModel.checkoutName.value = it },
              label = { Text("Recipient Full Name") },
              modifier = Modifier.fillMaxWidth(),
              shape = RoundedCornerShape(10.dp),
              singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
              value = checkoutAddress,
              onValueChange = { viewModel.checkoutAddress.value = it },
              label = { Text("Street Address, Apt/Suite") },
              modifier = Modifier.fillMaxWidth(),
              shape = RoundedCornerShape(10.dp),
              singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
              OutlinedTextField(
                value = checkoutCity,
                onValueChange = { viewModel.checkoutCity.value = it },
                label = { Text("City, State") },
                modifier = Modifier.weight(1.3f),
                shape = RoundedCornerShape(10.dp),
                singleLine = true
              )
              OutlinedTextField(
                value = checkoutZip,
                onValueChange = { viewModel.checkoutZip.value = it },
                label = { Text("ZIP Code") },
                modifier = Modifier.weight(0.7f),
                shape = RoundedCornerShape(10.dp),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
              )
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
              value = checkoutPhone,
              onValueChange = { viewModel.checkoutPhone.value = it },
              label = { Text("Phone Number for Courier Delivery Updates") },
              modifier = Modifier.fillMaxWidth(),
              shape = RoundedCornerShape(10.dp),
              singleLine = true,
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
            )
          }
        }
      }

      // STEP 2: Secure Payment Method Selector
      item {
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = SandSurface)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text(
              text = "2. Secure Payment Gateway",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = TextPrimary
            )
            Text(
              text = "Choose your preferred payment method. Encrypted end-to-end.",
              style = MaterialTheme.typography.bodySmall,
              color = TextSecondary
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Option 1: Credit / Debit Card
            PaymentMethodTile(
              title = "Credit or Debit Card",
              subtitle = "Visa, Mastercard, Amex • Instant Tokenized Checkout",
              icon = Icons.Default.CreditCard,
              selected = selectedPaymentMethod == PaymentMethodType.CREDIT_DEBIT_CARD,
              onClick = { viewModel.selectedPaymentMethod.value = PaymentMethodType.CREDIT_DEBIT_CARD }
            )

            // Dynamic Interactive Card UI if selected
            AnimatedVisibility(visible = selectedPaymentMethod == PaymentMethodType.CREDIT_DEBIT_CARD) {
              Column(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(top = 10.dp)
              ) {
                // Interactive Card Visual Preview
                Card(
                  modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .shadow(8.dp, RoundedCornerShape(16.dp)),
                  shape = RoundedCornerShape(16.dp),
                  colors = CardDefaults.cardColors(containerColor = Color(0xFF003823))
                ) {
                  Box(
                    modifier = Modifier
                      .fillMaxSize()
                      .background(
                        Brush.linearGradient(
                          listOf(Color(0xFF005A3C), Color(0xFF003823), Color(0xFF00875A))
                        )
                      )
                      .padding(16.dp)
                  ) {
                    Column(
                      modifier = Modifier.fillMaxSize(),
                      verticalArrangement = Arrangement.SpaceBetween
                    ) {
                      Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                      ) {
                        // Gold Chip
                        Surface(
                          modifier = Modifier.size(34.dp, 24.dp),
                          shape = RoundedCornerShape(4.dp),
                          color = Color(0xFFFFD54F)
                        ) {}

                        Text(
                          text = "MORE SECURE PAY",
                          style = MaterialTheme.typography.labelSmall,
                          color = Color(0xFFFFD54F),
                          fontWeight = FontWeight.Bold,
                          letterSpacing = 2.sp
                        )
                      }

                      // Card Number
                      Text(
                        text = cardNumber.ifBlank { "•••• •••• •••• ••••" },
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontFamily = FontFamily.Monospace,
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.Bold
                      )

                      Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                      ) {
                        Column {
                          Text(text = "CARDHOLDER", style = MaterialTheme.typography.labelSmall, fontSize = 9.sp, color = Color(0xFFB0A294))
                          Text(
                            text = cardHolder.ifBlank { "YOUR NAME" }.uppercase(),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold
                          )
                        }

                        Column(horizontalAlignment = Alignment.End) {
                          Text(text = "EXPIRES", style = MaterialTheme.typography.labelSmall, fontSize = 9.sp, color = Color(0xFFB0A294))
                          Text(
                            text = cardExpiry.ifBlank { "MM/YY" },
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold
                          )
                        }
                      }
                    }
                  }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Card Input fields
                OutlinedTextField(
                  value = cardNumber,
                  onValueChange = { viewModel.cardNumber.value = it },
                  label = { Text("Card Number") },
                  modifier = Modifier.fillMaxWidth().testTag("card_number_input"),
                  shape = RoundedCornerShape(10.dp),
                  singleLine = true,
                  keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                  value = cardHolder,
                  onValueChange = { viewModel.cardHolder.value = it },
                  label = { Text("Name on Card") },
                  modifier = Modifier.fillMaxWidth(),
                  shape = RoundedCornerShape(10.dp),
                  singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                  OutlinedTextField(
                    value = cardExpiry,
                    onValueChange = { viewModel.cardExpiry.value = it },
                    label = { Text("MM/YY") },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true
                  )
                  OutlinedTextField(
                    value = cardCvv,
                    onValueChange = { viewModel.cardCvv.value = it },
                    label = { Text("CVV (3 Digits)") },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
                  )
                }
              }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Option 2: Google Pay
            PaymentMethodTile(
              title = "Google Pay",
              subtitle = "Fast, encrypted 1-tap checkout with biometric lock",
              icon = Icons.Default.PhoneAndroid,
              selected = selectedPaymentMethod == PaymentMethodType.GOOGLE_PAY,
              onClick = { viewModel.selectedPaymentMethod.value = PaymentMethodType.GOOGLE_PAY }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Option 3: UPI / Instant NetBanking
            PaymentMethodTile(
              title = "UPI / Instant Transfer",
              subtitle = "Pay directly from your bank via Virtual Payment ID",
              icon = Icons.Default.AccountBalance,
              selected = selectedPaymentMethod == PaymentMethodType.UPI_INSTANT,
              onClick = { viewModel.selectedPaymentMethod.value = PaymentMethodType.UPI_INSTANT }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Option 4: Cash on Delivery
            PaymentMethodTile(
              title = "Cash on Delivery",
              subtitle = "Pay upon receiving your handmade craft parcel",
              icon = Icons.Default.LocalAtm,
              selected = selectedPaymentMethod == PaymentMethodType.CASH_ON_DELIVERY,
              onClick = { viewModel.selectedPaymentMethod.value = PaymentMethodType.CASH_ON_DELIVERY }
            )
          }
        }
      }

      // Order Summary Card
      item {
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = SandSurface)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text("Order Summary", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))

            cartItemsWithProducts.forEach { item ->
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Text(
                  text = "${item.cartItem.quantity}x ${item.product.title}",
                  style = MaterialTheme.typography.bodySmall,
                  color = TextSecondary,
                  modifier = Modifier.weight(1f)
                )
                val itemTotalFormatted = if ((item.product.price * item.cartItem.quantity) % 1.0 == 0.0) "${(item.product.price * item.cartItem.quantity).toInt()}" else String.format("%.2f", item.product.price * item.cartItem.quantity)
                Text(
                  text = "₹$itemTotalFormatted",
                  style = MaterialTheme.typography.bodySmall,
                  fontWeight = FontWeight.SemiBold
                )
              }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(SandBorder))
            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
              Text("Total Charged", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
              val totalFormatted = if (total % 1.0 == 0.0) "${total.toInt()}" else String.format("%.2f", total)
              Text("₹$totalFormatted", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = TerracottaPrimary)
            }
          }
        }
      }
    }
  }

  // 3DS 2.0 OTP VERIFICATION MODAL DIALOG
  if (showOtpModal) {
    Dialog(onDismissRequest = { viewModel.showOtpModal.value = false }) {
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .padding(12.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = SandSurface)
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          horizontalAlignment = Alignment.CenterHorizontally
        ) {
          Box(
            modifier = Modifier
              .size(54.dp)
              .clip(CircleShape)
              .background(SageContainer),
            contentAlignment = Alignment.Center
          ) {
            Icon(Icons.Default.Shield, contentDescription = null, tint = SageSecondary, modifier = Modifier.size(28.dp))
          }

          Spacer(modifier = Modifier.height(12.dp))

          Text(
            text = "3D-Secure 2.0 Verification",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
          )

          Text(
            text = "Artisan Vault Bank Protection",
            style = MaterialTheme.typography.labelSmall,
            color = SageSecondary,
            fontWeight = FontWeight.SemiBold
          )

          Spacer(modifier = Modifier.height(12.dp))

          val totalFormatted = if (total % 1.0 == 0.0) "${total.toInt()}" else String.format("%.2f", total)
          Text(
            text = "A one-time verification code was sent to ${checkoutPhone.takeLast(4).padStart(12, '*')}. Authorize total of ₹$totalFormatted.",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
          )

          Spacer(modifier = Modifier.height(16.dp))

          OutlinedTextField(
            value = otpCodeInput,
            onValueChange = { viewModel.otpCodeInput.value = it },
            label = { Text("Enter 6-Digit OTP") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().testTag("otp_input"),
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = TerracottaPrimary)
          )

          Spacer(modifier = Modifier.height(20.dp))

          Button(
            onClick = { viewModel.confirmAndPlaceOrder() },
            modifier = Modifier
              .fillMaxWidth()
              .height(48.dp)
              .testTag("confirm_otp_btn"),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
          ) {
            Text("Authorize & Confirm Payment", fontWeight = FontWeight.Bold)
          }

          Spacer(modifier = Modifier.height(8.dp))

          Text(
            text = "🔒 256-Bit Financial Encryption by Artisan Pay",
            style = MaterialTheme.typography.labelSmall,
            color = TextMuted,
            fontSize = 10.sp
          )
        }
      }
    }
  }

  // ORDER SUCCESS CELEBRATION MODAL
  if (orderSuccessDialog != null) {
    val order = orderSuccessDialog!!
    Dialog(onDismissRequest = { viewModel.orderSuccessDialog.value = null }) {
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .padding(12.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = SandSurface)
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          horizontalAlignment = Alignment.CenterHorizontally
        ) {
          Box(
            modifier = Modifier
              .size(64.dp)
              .clip(CircleShape)
              .background(SuccessGreenContainer),
            contentAlignment = Alignment.Center
          ) {
            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(36.dp))
          }

          Spacer(modifier = Modifier.height(12.dp))

          Text(
            text = "Payment Verified & Order Placed! 🎉",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = TextPrimary,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
          )

          Text(
            text = "Order #${order.orderId}",
            style = MaterialTheme.typography.labelMedium,
            color = TerracottaPrimary,
            fontWeight = FontWeight.Bold
          )

          Spacer(modifier = Modifier.height(10.dp))

          Surface(
            shape = RoundedCornerShape(12.dp),
            color = SandSurfaceVariant,
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(modifier = Modifier.padding(12.dp)) {
              Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Total Paid:", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                val paidFormatted = if (order.totalAmount % 1.0 == 0.0) "${order.totalAmount.toInt()}" else String.format("%.2f", order.totalAmount)
                Text("₹$paidFormatted", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
              }
              Spacer(modifier = Modifier.height(4.dp))
              Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Artisan Status:", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Text(order.status, style = MaterialTheme.typography.bodySmall, color = SageSecondary, fontWeight = FontWeight.Bold)
              }
              Spacer(modifier = Modifier.height(4.dp))
              Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("EcoCourier Driver:", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Text(order.courierDriverName, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
              }
            }
          }

          Spacer(modifier = Modifier.height(18.dp))

          Button(
            onClick = {
              val oid = order.orderId
              viewModel.orderSuccessDialog.value = null
              viewModel.setTab(AppTab.ORDERS)
              onOrderSuccessViewTracking(oid)
            },
            modifier = Modifier
              .fillMaxWidth()
              .height(48.dp)
              .testTag("track_order_now_btn"),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
          ) {
            Text("Track Live Artisan Order 🚚", fontWeight = FontWeight.Bold)
          }

          Spacer(modifier = Modifier.height(8.dp))

          Button(
            onClick = {
              viewModel.orderSuccessDialog.value = null
              viewModel.setTab(AppTab.SHOP)
            },
            modifier = Modifier
              .fillMaxWidth()
              .height(44.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SandSurfaceVariant, contentColor = TextPrimary)
          ) {
            Text("Continue Handcrafted Shopping")
          }
        }
      }
    }
  }
}

@Composable
fun PaymentMethodTile(
  title: String,
  subtitle: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  selected: Boolean,
  onClick: () -> Unit
) {
  Surface(
    modifier = Modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(12.dp))
      .border(
        width = if (selected) 1.5.dp else 1.dp,
        color = if (selected) TerracottaPrimary else SandBorder,
        shape = RoundedCornerShape(12.dp)
      )
      .clickable { onClick() },
    color = if (selected) TerracottaContainer.copy(alpha = 0.5f) else SandSurfaceVariant
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      RadioButton(
        selected = selected,
        onClick = onClick,
        colors = RadioButtonDefaults.colors(selectedColor = TerracottaPrimary)
      )

      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = if (selected) TerracottaDark else TextSecondary,
        modifier = Modifier.size(24.dp)
      )

      Spacer(modifier = Modifier.width(10.dp))

      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = title,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = TextPrimary
        )
        Text(
          text = subtitle,
          style = MaterialTheme.typography.bodySmall,
          color = TextSecondary,
          fontSize = 11.sp
        )
      }
    }
  }
}

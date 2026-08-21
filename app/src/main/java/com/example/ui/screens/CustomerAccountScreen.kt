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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.HeadsetMic
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockReset
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.AppTab
import com.example.ui.ArtisanViewModel
import com.example.ui.CustomerAuthMode
import com.example.ui.theme.AmberContainer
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
import com.example.ui.theme.WarningAmber

@Composable
fun CustomerAccountScreen(
  viewModel: ArtisanViewModel,
  modifier: Modifier = Modifier
) {
  val loggedInCustomer by viewModel.loggedInCustomer.collectAsState()
  val authMode by viewModel.custAuthMode.collectAsState()

  val loginInput by viewModel.custLoginInput.collectAsState()
  val passwordInput by viewModel.custPasswordInput.collectAsState()

  val regFullName by viewModel.custRegFullName.collectAsState()
  val regEmail by viewModel.custRegEmail.collectAsState()
  val regPhone by viewModel.custRegPhone.collectAsState()
  val regAddress by viewModel.custRegAddress.collectAsState()
  val regPassword by viewModel.custRegPassword.collectAsState()
  val regConfirmPassword by viewModel.custRegConfirmPassword.collectAsState()

  val resetInput by viewModel.custResetInput.collectAsState()
  val resetOtp by viewModel.custResetOtp.collectAsState()
  val resetNewPassword by viewModel.custResetNewPassword.collectAsState()
  val resetConfirmPassword by viewModel.custResetConfirmPassword.collectAsState()
  val resetStep by viewModel.custResetStep.collectAsState()

  val errorMessage by viewModel.custAuthError.collectAsState()
  val successMessage by viewModel.custAuthSuccess.collectAsState()
  val isLoading by viewModel.isCustAuthLoading.collectAsState()

  var isPasswordVisible by remember { mutableStateOf(false) }
  var isResetPasswordVisible by remember { mutableStateOf(false) }
  var showEditAddressDialog by remember { mutableStateOf(false) }
  var editedAddressInput by remember { mutableStateOf("") }

  // IF LOGGED IN: DISPLAY CUSTOMER DASHBOARD
  if (loggedInCustomer != null) {
    val customer = loggedInCustomer!!

    Column(
      modifier = modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background)
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 16.dp, vertical = 14.dp)
        .padding(bottom = 90.dp)
    ) {
      // Header Profile Card
      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = SandSurface),
        elevation = CardDefaults.cardElevation(2.dp)
      ) {
        Column(modifier = Modifier.padding(18.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Box(
              modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(TerracottaContainer),
              contentAlignment = Alignment.Center
            ) {
              Text(
                text = customer.fullName.split(" ").mapNotNull { it.firstOrNull()?.toString() }.take(2).joinToString("").ifBlank { "M" },
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = TerracottaDark,
                fontSize = 20.sp
              )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = customer.fullName,
                  style = MaterialTheme.typography.titleMedium,
                  fontWeight = FontWeight.Bold,
                  color = TextPrimary
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                  Icons.Default.Verified,
                  contentDescription = "Verified",
                  tint = TerracottaPrimary,
                  modifier = Modifier.size(16.dp)
                )
              }
              Text(
                text = customer.email,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
              )
              Text(
                text = customer.phoneNumber,
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted,
                fontSize = 11.sp
              )
            }
          }

          Spacer(modifier = Modifier.height(14.dp))

          // More Club Gold Membership Pill
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = AmberContainer,
            modifier = Modifier.fillMaxWidth()
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Stars, contentDescription = null, tint = AmberTertiary, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                  Text(text = customer.membershipTier, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = AmberTertiary)
                  Text(text = "5% Extra Cashback on all organic groceries", style = MaterialTheme.typography.labelSmall, color = TextSecondary, fontSize = 10.sp)
                }
              }
              Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color.White
              ) {
                Text(
                  text = "${customer.rewardPoints} Pts",
                  style = MaterialTheme.typography.labelSmall,
                  fontWeight = FontWeight.Bold,
                  color = AmberTertiary,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
              }
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      // Section 1: Saved Delivery Address
      Text(
        text = "Delivery Location",
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = TextPrimary,
        modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
      )

      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = SandSurface),
        elevation = CardDefaults.cardElevation(1.dp)
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(14.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Box(
            modifier = Modifier
              .size(38.dp)
              .clip(CircleShape)
              .background(TerracottaContainer),
            contentAlignment = Alignment.Center
          ) {
            Icon(Icons.Default.Home, contentDescription = null, tint = TerracottaPrimary, modifier = Modifier.size(20.dp))
          }

          Spacer(modifier = Modifier.width(12.dp))

          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "Primary Home Address",
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.SemiBold,
              color = TextPrimary
            )
            Text(
              text = customer.defaultAddress,
              style = MaterialTheme.typography.bodySmall,
              color = TextSecondary
            )
          }

          IconButton(onClick = {
            editedAddressInput = customer.defaultAddress
            showEditAddressDialog = true
          }) {
            Icon(Icons.Default.Edit, contentDescription = "Edit Address", tint = TerracottaPrimary, modifier = Modifier.size(18.dp))
          }
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      // Section 2: Quick Account Actions
      Text(
        text = "Quick Account Actions",
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = TextPrimary,
        modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
      )

      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = SandSurface),
        elevation = CardDefaults.cardElevation(1.dp)
      ) {
        Column {
          AccountActionRow(
            icon = Icons.Default.ReceiptLong,
            title = "My Grocery Orders & Live Tracking",
            subtitle = "Track real-time courier milestones & order history",
            onClick = { viewModel.setTab(AppTab.ORDERS) }
          )
          androidx.compose.material3.HorizontalDivider(color = SandBorder, thickness = 0.5.dp)

          AccountActionRow(
            icon = Icons.Default.LocalOffer,
            title = "More Club Coupons & Deals",
            subtitle = "Instant flat ₹100 discounts and weekend savings",
            onClick = { viewModel.triggerSimulatedPushNotification() }
          )
          androidx.compose.material3.HorizontalDivider(color = SandBorder, thickness = 0.5.dp)

          AccountActionRow(
            icon = Icons.Default.CreditCard,
            title = "Saved Payment Methods",
            subtitle = "Manage UPI, Credit/Debit cards & More Wallet",
            onClick = { viewModel.setTab(AppTab.CART) }
          )
          androidx.compose.material3.HorizontalDivider(color = SandBorder, thickness = 0.5.dp)

          AccountActionRow(
            icon = Icons.Default.HeadsetMic,
            title = "24x7 Customer Help & Support",
            subtitle = "Instant live chat support & order resolution",
            onClick = { viewModel.triggerSimulatedPushNotification() }
          )
          androidx.compose.material3.HorizontalDivider(color = SandBorder, thickness = 0.5.dp)

          AccountActionRow(
            icon = Icons.Default.AdminPanelSettings,
            title = "Store Admin & Editor Dashboard 🛠️",
            subtitle = "Manage catalog, live orders, customers & broadcast alerts",
            onClick = { viewModel.requestAdminAccess() }
          )
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      // Sign Out Button
      Button(
        onClick = { viewModel.logoutCustomer() },
        modifier = Modifier
          .fillMaxWidth()
          .height(48.dp)
          .testTag("customer_logout_btn"),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
          containerColor = SandSurfaceVariant,
          contentColor = TextPrimary
        ),
        border = androidx.compose.foundation.BorderStroke(1.dp, SandBorder)
      ) {
        Icon(Icons.Default.Logout, contentDescription = null, tint = TextMuted, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = "Sign Out of Account", fontWeight = FontWeight.Bold, color = TextPrimary)
      }
    }

    // Edit Address Dialog
    if (showEditAddressDialog) {
      AlertDialog(
        onDismissRequest = { showEditAddressDialog = false },
        title = { Text("Update Delivery Address", fontWeight = FontWeight.Bold) },
        text = {
          OutlinedTextField(
            value = editedAddressInput,
            onValueChange = { editedAddressInput = it },
            label = { Text("Delivery Address & Landmark") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(10.dp)
          )
        },
        confirmButton = {
          Button(
            onClick = {
              if (editedAddressInput.isNotBlank()) {
                viewModel.updateCustomerDeliveryAddress(editedAddressInput.trim())
              }
              showEditAddressDialog = false
            },
            colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
          ) {
            Text("Save Address")
          }
        },
        dismissButton = {
          TextButton(onClick = { showEditAddressDialog = false }) {
            Text("Cancel")
          }
        }
      )
    }

    return
  }

  // -------------------------------------------------------------
  // IF NOT LOGGED IN: DISPLAY REBUILT CUSTOMER AUTH SCREEN
  // -------------------------------------------------------------

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .verticalScroll(rememberScrollState())
      .padding(horizontal = 16.dp, vertical = 16.dp)
      .padding(bottom = 90.dp),
    horizontalAlignment = Alignment.CenterHorizontally
  ) {
    // Top More Grocery Branding
    Box(
      modifier = Modifier
        .size(68.dp)
        .clip(CircleShape)
        .background(TerracottaContainer),
      contentAlignment = Alignment.Center
    ) {
      Icon(
        imageVector = Icons.Default.ShoppingBag,
        contentDescription = null,
        tint = TerracottaPrimary,
        modifier = Modifier.size(36.dp)
      )
    }

    Spacer(modifier = Modifier.height(10.dp))

    Text(
      text = "More Supermarket",
      style = MaterialTheme.typography.headlineMedium,
      fontWeight = FontWeight.Bold,
      color = TextPrimary
    )

    Text(
      text = "Fresh produce, daily essentials & groceries in minutes",
      style = MaterialTheme.typography.bodySmall,
      color = TextSecondary
    )

    Spacer(modifier = Modifier.height(16.dp))

    // Notification / Feedback Alerts
    AnimatedVisibility(visible = errorMessage != null) {
      errorMessage?.let { msg ->
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
          shape = RoundedCornerShape(12.dp),
          colors = CardDefaults.cardColors(containerColor = AmberContainer),
          border = androidx.compose.foundation.BorderStroke(1.dp, WarningAmber)
        ) {
          Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(Icons.Default.Error, contentDescription = null, tint = WarningAmber, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(10.dp))
            Text(text = msg, style = MaterialTheme.typography.bodySmall, color = AmberTertiary, fontWeight = FontWeight.SemiBold)
          }
        }
      }
    }

    AnimatedVisibility(visible = successMessage != null) {
      successMessage?.let { msg ->
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
          shape = RoundedCornerShape(12.dp),
          colors = CardDefaults.cardColors(containerColor = SuccessGreenContainer),
          border = androidx.compose.foundation.BorderStroke(1.dp, SuccessGreen)
        ) {
          Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(10.dp))
            Text(text = msg, style = MaterialTheme.typography.bodySmall, color = SuccessGreen, fontWeight = FontWeight.SemiBold)
          }
        }
      }
    }

    // AUTH MODE TABS (When not in Reset Password)
    if (authMode != CustomerAuthMode.RESET_PASSWORD) {
      TabRow(
        selectedTabIndex = if (authMode == CustomerAuthMode.LOGIN) 0 else 1,
        containerColor = SandSurfaceVariant,
        contentColor = TerracottaPrimary,
        indicator = { tabPositions ->
          TabRowDefaults.SecondaryIndicator(
            modifier = Modifier.tabIndicatorOffset(tabPositions[if (authMode == CustomerAuthMode.LOGIN) 0 else 1]),
            color = TerracottaPrimary
          )
        },
        modifier = Modifier
          .clip(RoundedCornerShape(12.dp))
          .fillMaxWidth()
      ) {
        Tab(
          selected = authMode == CustomerAuthMode.LOGIN,
          onClick = { viewModel.setCustomerAuthMode(CustomerAuthMode.LOGIN) },
          text = {
            Text(
              "Customer Sign In",
              fontWeight = if (authMode == CustomerAuthMode.LOGIN) FontWeight.Bold else FontWeight.Normal
            )
          },
          modifier = Modifier.testTag("tab_customer_login")
        )
        Tab(
          selected = authMode == CustomerAuthMode.REGISTER,
          onClick = { viewModel.setCustomerAuthMode(CustomerAuthMode.REGISTER) },
          text = {
            Text(
              "Create Account",
              fontWeight = if (authMode == CustomerAuthMode.REGISTER) FontWeight.Bold else FontWeight.Normal
            )
          },
          modifier = Modifier.testTag("tab_customer_register")
        )
      }

      Spacer(modifier = Modifier.height(16.dp))
    }

    // -------------------------------------------------------------
    // VIEW 1: CUSTOMER LOGIN
    // -------------------------------------------------------------
    if (authMode == CustomerAuthMode.LOGIN) {
      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SandSurface),
        elevation = CardDefaults.cardElevation(2.dp)
      ) {
        Column(modifier = Modifier.padding(18.dp)) {
          Text(
            text = "Welcome Back!",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
          )
          Text(
            text = "Sign in to access your More grocery cart, live orders & club rewards.",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
          )

          Spacer(modifier = Modifier.height(14.dp))

          // Email / Phone
          OutlinedTextField(
            value = loginInput,
            onValueChange = { viewModel.custLoginInput.value = it },
            label = { Text("Email Address / Mobile Number") },
            placeholder = { Text("keerthi.vicky@example.com") },
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = TerracottaPrimary) },
            singleLine = true,
            modifier = Modifier
              .fillMaxWidth()
              .testTag("customer_login_input"),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
              focusedBorderColor = TerracottaPrimary,
              unfocusedBorderColor = SandBorder
            )
          )

          Spacer(modifier = Modifier.height(10.dp))

          // Password
          OutlinedTextField(
            value = passwordInput,
            onValueChange = { viewModel.custPasswordInput.value = it },
            label = { Text("Password") },
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = TerracottaPrimary) },
            trailingIcon = {
              IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                Icon(
                  imageVector = if (isPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                  contentDescription = "Toggle password"
                )
              }
            },
            visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier
              .fillMaxWidth()
              .testTag("customer_password_input"),
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            colors = OutlinedTextFieldDefaults.colors(
              focusedBorderColor = TerracottaPrimary,
              unfocusedBorderColor = SandBorder
            )
          )

          // Forgot Password Link
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
          ) {
            TextButton(
              onClick = { viewModel.setCustomerAuthMode(CustomerAuthMode.RESET_PASSWORD) },
              modifier = Modifier.testTag("customer_forgot_password_btn")
            ) {
              Text(
                text = "Forgot password? Reset OTP",
                style = MaterialTheme.typography.labelSmall,
                color = TerracottaPrimary,
                fontWeight = FontWeight.SemiBold
              )
            }
          }

          Spacer(modifier = Modifier.height(6.dp))

          // Login Submit Button
          Button(
            onClick = { viewModel.loginCustomer() },
            enabled = !isLoading,
            modifier = Modifier
              .fillMaxWidth()
              .height(50.dp)
              .testTag("customer_login_submit_btn"),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
          ) {
            if (isLoading) {
              CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
              Spacer(modifier = Modifier.width(8.dp))
              Text("Signing in...", fontWeight = FontWeight.Bold)
            } else {
              Icon(Icons.Default.Security, contentDescription = null, modifier = Modifier.size(18.dp))
              Spacer(modifier = Modifier.width(8.dp))
              Text("Sign In to More Account", fontWeight = FontWeight.Bold)
            }
          }

          Spacer(modifier = Modifier.height(16.dp))

          // Quick Demo Customer Accounts
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = SandSurfaceVariant,
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(modifier = Modifier.padding(12.dp)) {
              Text(
                text = "⚡ Quick Customer Demo Accounts (1-Tap Auto Fill):",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = TextSecondary
              )
              Spacer(modifier = Modifier.height(8.dp))
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
              ) {
                Button(
                  onClick = { viewModel.quickFillCustomerDemo("keerthi.vicky@example.com", "password123") },
                  modifier = Modifier.weight(1f),
                  shape = RoundedCornerShape(8.dp),
                  colors = ButtonDefaults.buttonColors(containerColor = SandSurface, contentColor = TextPrimary),
                  border = androidx.compose.foundation.BorderStroke(1.dp, SandBorder)
                ) {
                  Text("👤 Keerthi Vicky", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }

                Button(
                  onClick = { viewModel.quickFillCustomerDemo("sarah.chen@example.com", "password123") },
                  modifier = Modifier.weight(1f),
                  shape = RoundedCornerShape(8.dp),
                  colors = ButtonDefaults.buttonColors(containerColor = SandSurface, contentColor = TextPrimary),
                  border = androidx.compose.foundation.BorderStroke(1.dp, SandBorder)
                ) {
                  Text("👩 Sarah Chen", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
              }

              Spacer(modifier = Modifier.height(12.dp))

              // Store Manager / Admin Portal shortcut
              Button(
                onClick = { viewModel.openAdminAuthScreen() },
                modifier = Modifier
                  .fillMaxWidth()
                  .testTag("open_admin_portal_login_btn"),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                  containerColor = TerracottaDark,
                  contentColor = Color.White
                )
              ) {
                Icon(Icons.Default.AdminPanelSettings, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("🛠️ Open Store Admin Portal (Login & Register)", fontSize = 11.sp, fontWeight = FontWeight.Bold)
              }
            }
          }
        }
      }
    }

    // -------------------------------------------------------------
    // VIEW 2: REGISTER NEW CUSTOMER
    // -------------------------------------------------------------
    if (authMode == CustomerAuthMode.REGISTER) {
      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SandSurface),
        elevation = CardDefaults.cardElevation(2.dp)
      ) {
        Column(modifier = Modifier.padding(18.dp)) {
          Text(
            text = "Create Your More Account",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
          )
          Text(
            text = "Register to enjoy express 15-min delivery and 100 welcome Club Points.",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
          )

          Spacer(modifier = Modifier.height(14.dp))

          // Full Name
          OutlinedTextField(
            value = regFullName,
            onValueChange = { viewModel.custRegFullName.value = it },
            label = { Text("Full Name") },
            placeholder = { Text("Keerthi Vicky") },
            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = TerracottaPrimary) },
            singleLine = true,
            modifier = Modifier
              .fillMaxWidth()
              .testTag("reg_customer_name"),
            shape = RoundedCornerShape(12.dp)
          )

          Spacer(modifier = Modifier.height(8.dp))

          // Email
          OutlinedTextField(
            value = regEmail,
            onValueChange = { viewModel.custRegEmail.value = it },
            label = { Text("Email Address") },
            placeholder = { Text("keerthi.vicky@example.com") },
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = SageSecondary) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
          )

          Spacer(modifier = Modifier.height(8.dp))

          // Phone
          OutlinedTextField(
            value = regPhone,
            onValueChange = { viewModel.custRegPhone.value = it },
            label = { Text("Mobile Phone Number") },
            placeholder = { Text("+1 (555) 492-3810") },
            leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = SageSecondary) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
          )

          Spacer(modifier = Modifier.height(8.dp))

          // Delivery Address
          OutlinedTextField(
            value = regAddress,
            onValueChange = { viewModel.custRegAddress.value = it },
            label = { Text("Default Delivery Address") },
            placeholder = { Text("742 Evergreen Terrace, Portland, OR") },
            leadingIcon = { Icon(Icons.Default.Home, contentDescription = null, tint = TextMuted) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
          )

          Spacer(modifier = Modifier.height(8.dp))

          // Password
          OutlinedTextField(
            value = regPassword,
            onValueChange = { viewModel.custRegPassword.value = it },
            label = { Text("Create Password (min 6 chars)") },
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = TerracottaPrimary) },
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
          )

          Spacer(modifier = Modifier.height(8.dp))

          // Confirm Password
          OutlinedTextField(
            value = regConfirmPassword,
            onValueChange = { viewModel.custRegConfirmPassword.value = it },
            label = { Text("Confirm Password") },
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = TerracottaPrimary) },
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
          )

          Spacer(modifier = Modifier.height(16.dp))

          Button(
            onClick = { viewModel.registerCustomer() },
            enabled = !isLoading,
            modifier = Modifier
              .fillMaxWidth()
              .height(50.dp)
              .testTag("submit_register_customer_btn"),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
          ) {
            if (isLoading) {
              CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
              Spacer(modifier = Modifier.width(8.dp))
              Text("Creating Account...", fontWeight = FontWeight.Bold)
            } else {
              Icon(Icons.Default.Stars, contentDescription = null, modifier = Modifier.size(18.dp))
              Spacer(modifier = Modifier.width(8.dp))
              Text("Create Account & Claim 100 Pts", fontWeight = FontWeight.Bold)
            }
          }
        }
      }
    }

    // -------------------------------------------------------------
    // VIEW 3: RESET PASSWORD FLOW
    // -------------------------------------------------------------
    if (authMode == CustomerAuthMode.RESET_PASSWORD) {
      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SandSurface),
        elevation = CardDefaults.cardElevation(2.dp)
      ) {
        Column(modifier = Modifier.padding(18.dp)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(AmberContainer),
              contentAlignment = Alignment.Center
            ) {
              Icon(Icons.Default.LockReset, contentDescription = null, tint = AmberTertiary, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text(
                text = "Reset Customer Password",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
              )
              Text(
                text = "Step $resetStep of 2: ${if (resetStep == 1) "Send Verification Code" else "Set New Password"}",
                style = MaterialTheme.typography.labelSmall,
                color = AmberTertiary,
                fontWeight = FontWeight.SemiBold
              )
            }
          }

          Spacer(modifier = Modifier.height(14.dp))

          // STEP 1: Enter email/phone to send OTP
          if (resetStep == 1) {
            Text(
              text = "Enter your registered email address or phone number to receive a one-time verification code.",
              style = MaterialTheme.typography.bodySmall,
              color = TextSecondary
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
              value = resetInput,
              onValueChange = { viewModel.custResetInput.value = it },
              label = { Text("Registered Email / Phone") },
              placeholder = { Text("keerthi.vicky@example.com") },
              leadingIcon = { Icon(Icons.Default.AccountCircle, contentDescription = null, tint = AmberTertiary) },
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("cust_reset_input"),
              shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
              onClick = { viewModel.sendCustomerResetOtp() },
              enabled = !isLoading,
              modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("send_cust_reset_otp_btn"),
              shape = RoundedCornerShape(12.dp),
              colors = ButtonDefaults.buttonColors(containerColor = AmberTertiary)
            ) {
              if (isLoading) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
              } else {
                Text("Send Security Verification OTP 📲", fontWeight = FontWeight.Bold)
              }
            }
          }

          // STEP 2: Enter OTP & New Password
          if (resetStep == 2) {
            Surface(
              shape = RoundedCornerShape(10.dp),
              color = SageContainer,
              modifier = Modifier.fillMaxWidth()
            ) {
              Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = SageSecondary, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text = "Security code sent! Enter OTP '849201' and create your new password.",
                  style = MaterialTheme.typography.labelSmall,
                  color = SageSecondary,
                  fontWeight = FontWeight.SemiBold
                )
              }
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
              value = resetOtp,
              onValueChange = { viewModel.custResetOtp.value = it },
              label = { Text("6-Digit Security OTP Code") },
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("cust_reset_otp_input"),
              shape = RoundedCornerShape(12.dp),
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
              value = resetNewPassword,
              onValueChange = { viewModel.custResetNewPassword.value = it },
              label = { Text("New Password (min 6 chars)") },
              leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = TerracottaPrimary) },
              trailingIcon = {
                IconButton(onClick = { isResetPasswordVisible = !isResetPasswordVisible }) {
                  Icon(
                    imageVector = if (isResetPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                    contentDescription = "Toggle password"
                  )
                }
              },
              visualTransformation = if (isResetPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("cust_reset_new_pwd_input"),
              shape = RoundedCornerShape(12.dp),
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
              value = resetConfirmPassword,
              onValueChange = { viewModel.custResetConfirmPassword.value = it },
              label = { Text("Confirm New Password") },
              leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = TerracottaPrimary) },
              visualTransformation = PasswordVisualTransformation(),
              singleLine = true,
              modifier = Modifier.fillMaxWidth(),
              shape = RoundedCornerShape(12.dp),
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
              onClick = { viewModel.verifyAndResetCustomerPassword() },
              enabled = !isLoading,
              modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("confirm_cust_reset_pwd_btn"),
              shape = RoundedCornerShape(12.dp),
              colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
            ) {
              if (isLoading) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
              } else {
                Text("Confirm & Save New Password 🔑", fontWeight = FontWeight.Bold)
              }
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          TextButton(
            onClick = { viewModel.setCustomerAuthMode(CustomerAuthMode.LOGIN) },
            modifier = Modifier.fillMaxWidth()
          ) {
            Text(
              text = "← Back to Customer Sign In",
              color = TextSecondary,
              style = MaterialTheme.typography.bodySmall,
              fontWeight = FontWeight.SemiBold
            )
          }
        }
      }
    }
  }
}

@Composable
private fun AccountActionRow(
  icon: ImageVector,
  title: String,
  subtitle: String,
  onClick: () -> Unit
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .clickable(onClick = onClick)
      .padding(horizontal = 14.dp, vertical = 12.dp),
    verticalAlignment = Alignment.CenterVertically
  ) {
    Icon(
      imageVector = icon,
      contentDescription = null,
      tint = TerracottaPrimary,
      modifier = Modifier.size(22.dp)
    )

    Spacer(modifier = Modifier.width(14.dp))

    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.SemiBold,
        color = TextPrimary
      )
      Text(
        text = subtitle,
        style = MaterialTheme.typography.labelSmall,
        color = TextSecondary,
        fontSize = 11.sp
      )
    }

    Icon(
      imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
      contentDescription = null,
      tint = TextMuted,
      modifier = Modifier.size(14.dp)
    )
  }
}

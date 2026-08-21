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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.AdminAuthMode
import com.example.ui.ArtisanViewModel
import com.example.ui.theme.SandBorder
import com.example.ui.theme.SandSurface
import com.example.ui.theme.SandSurfaceVariant
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

private val AdminDarkHeader = Color(0xFF0F172A)
private val AdminPrimaryCrimson = Color(0xFF881337)
private val AdminCrimsonContainer = Color(0xFFFFE4E6)
private val AdminAccentGreen = Color(0xFF135E35)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminAuthScreen(
  viewModel: ArtisanViewModel,
  onBack: () -> Unit,
  modifier: Modifier = Modifier
) {
  val authMode by viewModel.adminAuthMode.collectAsState()
  val errorMessage by viewModel.adminAuthErrorMessage.collectAsState()
  val successMessage by viewModel.adminAuthSuccessMessage.collectAsState()
  val isLoading by viewModel.isAdminAuthLoading.collectAsState()

  // Login inputs
  val loginEmail by viewModel.adminLoginEmail.collectAsState()
  val loginPassword by viewModel.adminLoginPassword.collectAsState()
  val loginPasscode by viewModel.adminLoginPasscode.collectAsState()

  // Register inputs
  val regFullName by viewModel.adminRegFullName.collectAsState()
  val regEmail by viewModel.adminRegEmail.collectAsState()
  val regRole by viewModel.adminRegRole.collectAsState()
  val regPassword by viewModel.adminRegPassword.collectAsState()
  val regConfirmPassword by viewModel.adminRegConfirmPassword.collectAsState()
  val regSecretCode by viewModel.adminRegSecretCode.collectAsState()

  var isLoginPasswordVisible by remember { mutableStateOf(false) }
  var isLoginCodeVisible by remember { mutableStateOf(false) }
  var isRegPasswordVisible by remember { mutableStateOf(false) }
  var isRegConfirmPasswordVisible by remember { mutableStateOf(false) }
  var isRegCodeVisible by remember { mutableStateOf(false) }
  var roleDropdownExpanded by remember { mutableStateOf(false) }

  val roleOptions = listOf(
    "Store Manager",
    "Store Owner",
    "Inventory & Stock Lead",
    "Head Cashier & Billing Lead",
    "Store Operations Supervisor"
  )

  val focusManager = LocalFocusManager.current

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(Color(0xFFF8FAFC))
      .verticalScroll(rememberScrollState())
  ) {
    // 1. TOP APP BAR
    Surface(
      color = AdminDarkHeader,
      modifier = Modifier.fillMaxWidth()
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 12.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        IconButton(
          onClick = onBack,
          modifier = Modifier.testTag("admin_auth_back_btn")
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Back to Store",
            tint = Color.White
          )
        }

        Spacer(modifier = Modifier.width(6.dp))

        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = "Store Admin Portal",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
          Text(
            text = "Nethaji Supermarket Management",
            style = MaterialTheme.typography.labelSmall,
            color = Color(0xFF94A3B8),
            fontSize = 11.sp
          )
        }

        Surface(
          shape = RoundedCornerShape(20.dp),
          color = Color(0xFF1E293B)
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(
              imageVector = Icons.Default.Shield,
              contentDescription = null,
              tint = Color(0xFF38BDF8),
              modifier = Modifier.size(13.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "SECURE",
              fontSize = 10.sp,
              fontWeight = FontWeight.Black,
              color = Color(0xFF38BDF8),
              letterSpacing = 0.5.sp
            )
          }
        }
      }
    }

    // 2. HERO BRANDING CARD
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .background(AdminDarkHeader)
        .padding(horizontal = 24.dp, vertical = 18.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Box(
        modifier = Modifier
          .size(64.dp)
          .clip(CircleShape)
          .background(AdminCrimsonContainer),
        contentAlignment = Alignment.Center
      ) {
        Icon(
          imageVector = Icons.Default.AdminPanelSettings,
          contentDescription = null,
          tint = AdminPrimaryCrimson,
          modifier = Modifier.size(34.dp)
        )
      }

      Spacer(modifier = Modifier.height(10.dp))

      Text(
        text = "Store Administration",
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Black,
        color = Color.White
      )

      Text(
        text = "Manage inventory catalog, reels, orders, customers & live store alerts",
        style = MaterialTheme.typography.bodySmall,
        color = Color(0xFF94A3B8),
        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
        modifier = Modifier.padding(top = 4.dp)
      )
    }

    // 3. TAB SELECTOR (LOGIN / REGISTER)
    TabRow(
      selectedTabIndex = if (authMode == AdminAuthMode.LOGIN) 0 else 1,
      containerColor = Color.White,
      contentColor = AdminPrimaryCrimson,
      indicator = { tabPositions ->
        TabRowDefaults.SecondaryIndicator(
          modifier = Modifier.tabIndicatorOffset(
            tabPositions[if (authMode == AdminAuthMode.LOGIN) 0 else 1]
          ),
          color = AdminPrimaryCrimson,
          height = 3.dp
        )
      }
    ) {
      Tab(
        selected = authMode == AdminAuthMode.LOGIN,
        onClick = { viewModel.setAdminAuthMode(AdminAuthMode.LOGIN) },
        text = {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Lock, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "Admin Sign In",
              fontWeight = if (authMode == AdminAuthMode.LOGIN) FontWeight.Bold else FontWeight.Medium
            )
          }
        },
        selectedContentColor = AdminPrimaryCrimson,
        unselectedContentColor = Color(0xFF64748B),
        modifier = Modifier.testTag("admin_tab_login")
      )

      Tab(
        selected = authMode == AdminAuthMode.REGISTER,
        onClick = { viewModel.setAdminAuthMode(AdminAuthMode.REGISTER) },
        text = {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.PersonAdd, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "Register Admin",
              fontWeight = if (authMode == AdminAuthMode.REGISTER) FontWeight.Bold else FontWeight.Medium
            )
          }
        },
        selectedContentColor = AdminPrimaryCrimson,
        unselectedContentColor = Color(0xFF64748B),
        modifier = Modifier.testTag("admin_tab_register")
      )
    }

    // 4. MAIN FORM CONTENT
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 18.dp, vertical = 18.dp)
        .padding(bottom = 60.dp)
    ) {
      // Feedback Banners
      if (errorMessage != null) {
        Surface(
          shape = RoundedCornerShape(10.dp),
          color = Color(0xFFFEE2E2),
          modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp)
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "⚠️ $errorMessage",
              color = Color(0xFFB91C1C),
              fontSize = 13.sp,
              fontWeight = FontWeight.SemiBold
            )
          }
        }
      }

      if (successMessage != null) {
        Surface(
          shape = RoundedCornerShape(10.dp),
          color = Color(0xFFDCFCE7),
          modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp)
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "✅ $successMessage",
              color = Color(0xFF15803D),
              fontSize = 13.sp,
              fontWeight = FontWeight.SemiBold
            )
          }
        }
      }

      // ==========================================
      // VIEW A: ADMIN SIGN IN FORM
      // ==========================================
      if (authMode == AdminAuthMode.LOGIN) {
        Card(
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = Color.White),
          elevation = CardDefaults.cardElevation(2.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(18.dp)) {
            Text(
              text = "Administrator Sign In",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = TextPrimary
            )
            Text(
              text = "Enter your store credentials and confidential security code",
              style = MaterialTheme.typography.bodySmall,
              color = TextSecondary,
              modifier = Modifier.padding(top = 2.dp, bottom = 16.dp)
            )

            // Email / Username
            OutlinedTextField(
              value = loginEmail,
              onValueChange = { viewModel.adminLoginEmail.value = it },
              label = { Text("Admin Email / Username") },
              placeholder = { Text("admin@nethajisupermarket.com") },
              leadingIcon = {
                Icon(Icons.Default.Email, contentDescription = null, tint = AdminPrimaryCrimson)
              },
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("admin_login_email_input"),
              shape = RoundedCornerShape(12.dp),
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Password
            OutlinedTextField(
              value = loginPassword,
              onValueChange = { viewModel.adminLoginPassword.value = it },
              label = { Text("Password") },
              leadingIcon = {
                Icon(Icons.Default.Lock, contentDescription = null, tint = AdminPrimaryCrimson)
              },
              trailingIcon = {
                IconButton(onClick = { isLoginPasswordVisible = !isLoginPasswordVisible }) {
                  Icon(
                    imageVector = if (isLoginPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                    contentDescription = null,
                    tint = Color(0xFF64748B)
                  )
                }
              },
              visualTransformation = if (isLoginPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("admin_login_password_input"),
              shape = RoundedCornerShape(12.dp),
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Next)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Admin Secret Code
            OutlinedTextField(
              value = loginPasscode,
              onValueChange = { input ->
                if (input.length <= 10) {
                  viewModel.adminLoginPasscode.value = input
                }
              },
              label = { Text("Admin Secret Code") },
              placeholder = { Text("••••") },
              leadingIcon = {
                Icon(Icons.Default.Key, contentDescription = null, tint = Color(0xFFB45309))
              },
              trailingIcon = {
                IconButton(onClick = { isLoginCodeVisible = !isLoginCodeVisible }) {
                  Icon(
                    imageVector = if (isLoginCodeVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                    contentDescription = null,
                    tint = Color(0xFF64748B)
                  )
                }
              },
              visualTransformation = if (isLoginCodeVisible) VisualTransformation.None else PasswordVisualTransformation(),
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("admin_login_secret_code_input"),
              shape = RoundedCornerShape(12.dp),
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword, imeAction = ImeAction.Done),
              keyboardActions = KeyboardActions(onDone = {
                focusManager.clearFocus()
                viewModel.loginAdmin()
              })
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
              onClick = {
                focusManager.clearFocus()
                viewModel.loginAdmin()
              },
              enabled = !isLoading,
              modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .testTag("admin_submit_login_btn"),
              shape = RoundedCornerShape(12.dp),
              colors = ButtonDefaults.buttonColors(containerColor = AdminPrimaryCrimson)
            ) {
              if (isLoading) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Verifying Credentials...", fontWeight = FontWeight.Bold)
              } else {
                Icon(Icons.Default.AdminPanelSettings, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Sign In to Admin Dashboard", fontWeight = FontWeight.Bold, fontSize = 15.sp)
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Quick register switcher
        Card(
          shape = RoundedCornerShape(14.dp),
          colors = CardDefaults.cardColors(containerColor = Color.White),
          border = androidx.compose.foundation.BorderStroke(1.dp, SandBorder),
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .clickable { viewModel.setAdminAuthMode(AdminAuthMode.REGISTER) }
              .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Column {
              Text(
                text = "New Store Manager or Staff?",
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                fontSize = 13.5.sp
              )
              Text(
                text = "Register with authorized Secret Code",
                fontSize = 11.5.sp,
                color = TextSecondary
              )
            }
            Text(
              text = "Register Admin →",
              color = AdminPrimaryCrimson,
              fontWeight = FontWeight.Bold,
              fontSize = 13.sp
            )
          }
        }
      }

      // ==========================================
      // VIEW B: ADMIN REGISTRATION FORM
      // ==========================================
      if (authMode == AdminAuthMode.REGISTER) {
        Card(
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = Color.White),
          elevation = CardDefaults.cardElevation(2.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Box(
                modifier = Modifier
                  .size(36.dp)
                  .clip(CircleShape)
                  .background(AdminCrimsonContainer),
                contentAlignment = Alignment.Center
              ) {
                Icon(Icons.Default.PersonAdd, contentDescription = null, tint = AdminPrimaryCrimson, modifier = Modifier.size(20.dp))
              }
              Spacer(modifier = Modifier.width(10.dp))
              Column {
                Text(
                  text = "Register New Admin",
                  style = MaterialTheme.typography.titleMedium,
                  fontWeight = FontWeight.Bold,
                  color = TextPrimary
                )
                Text(
                  text = "Restricted to authorized staff with Secret Code",
                  style = MaterialTheme.typography.labelSmall,
                  color = AdminPrimaryCrimson,
                  fontWeight = FontWeight.SemiBold
                )
              }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Full Name
            OutlinedTextField(
              value = regFullName,
              onValueChange = { viewModel.adminRegFullName.value = it },
              label = { Text("Admin Full Name") },
              placeholder = { Text("Vicky (Store Manager)") },
              leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = AdminPrimaryCrimson) },
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("admin_reg_name_input"),
              shape = RoundedCornerShape(12.dp),
              keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Email Address
            OutlinedTextField(
              value = regEmail,
              onValueChange = { viewModel.adminRegEmail.value = it },
              label = { Text("Admin Work Email") },
              placeholder = { Text("manager@nethajisupermarket.com") },
              leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = AdminPrimaryCrimson) },
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("admin_reg_email_input"),
              shape = RoundedCornerShape(12.dp),
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Role Dropdown
            ExposedDropdownMenuBox(
              expanded = roleDropdownExpanded,
              onExpandedChange = { roleDropdownExpanded = !roleDropdownExpanded }
            ) {
              OutlinedTextField(
                value = regRole,
                onValueChange = {},
                readOnly = true,
                label = { Text("Admin Role / Department") },
                leadingIcon = { Icon(Icons.Default.Badge, contentDescription = null, tint = AdminPrimaryCrimson) },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = roleDropdownExpanded) },
                modifier = Modifier
                  .fillMaxWidth()
                  .menuAnchor(MenuAnchorType.PrimaryNotEditable),
                shape = RoundedCornerShape(12.dp)
              )

              ExposedDropdownMenu(
                expanded = roleDropdownExpanded,
                onDismissRequest = { roleDropdownExpanded = false }
              ) {
                roleOptions.forEach { role ->
                  DropdownMenuItem(
                    text = { Text(role, fontWeight = if (regRole == role) FontWeight.Bold else FontWeight.Normal) },
                    onClick = {
                      viewModel.adminRegRole.value = role
                      roleDropdownExpanded = false
                    }
                  )
                }
              }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Password
            OutlinedTextField(
              value = regPassword,
              onValueChange = { viewModel.adminRegPassword.value = it },
              label = { Text("Create Password (min 6 chars)") },
              leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = AdminPrimaryCrimson) },
              trailingIcon = {
                IconButton(onClick = { isRegPasswordVisible = !isRegPasswordVisible }) {
                  Icon(
                    imageVector = if (isRegPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                    contentDescription = null,
                    tint = Color(0xFF64748B)
                  )
                }
              },
              visualTransformation = if (isRegPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("admin_reg_password_input"),
              shape = RoundedCornerShape(12.dp),
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Next)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Confirm Password
            OutlinedTextField(
              value = regConfirmPassword,
              onValueChange = { viewModel.adminRegConfirmPassword.value = it },
              label = { Text("Confirm Password") },
              leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = AdminPrimaryCrimson) },
              trailingIcon = {
                IconButton(onClick = { isRegConfirmPasswordVisible = !isRegConfirmPasswordVisible }) {
                  Icon(
                    imageVector = if (isRegConfirmPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                    contentDescription = null,
                    tint = Color(0xFF64748B)
                  )
                }
              },
              visualTransformation = if (isRegConfirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("admin_reg_confirm_password_input"),
              shape = RoundedCornerShape(12.dp),
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Next)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Mandatory Secret Registration Code
            OutlinedTextField(
              value = regSecretCode,
              onValueChange = { input ->
                if (input.length <= 10) {
                  viewModel.adminRegSecretCode.value = input
                }
              },
              label = { Text("Secret Registration Code (Mandatory)") },
              placeholder = { Text("••••") },
              leadingIcon = { Icon(Icons.Default.Key, contentDescription = null, tint = Color(0xFFB45309)) },
              trailingIcon = {
                IconButton(onClick = { isRegCodeVisible = !isRegCodeVisible }) {
                  Icon(
                    imageVector = if (isRegCodeVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                    contentDescription = null,
                    tint = Color(0xFF64748B)
                  )
                }
              },
              visualTransformation = if (isRegCodeVisible) VisualTransformation.None else PasswordVisualTransformation(),
              singleLine = true,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("admin_reg_secret_code_input"),
              shape = RoundedCornerShape(12.dp),
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword, imeAction = ImeAction.Done),
              keyboardActions = KeyboardActions(onDone = {
                focusManager.clearFocus()
                viewModel.registerAdmin()
              })
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
              onClick = {
                focusManager.clearFocus()
                viewModel.registerAdmin()
              },
              enabled = !isLoading,
              modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .testTag("admin_submit_register_btn"),
              shape = RoundedCornerShape(12.dp),
              colors = ButtonDefaults.buttonColors(containerColor = AdminPrimaryCrimson)
            ) {
              if (isLoading) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Creating Admin Account...", fontWeight = FontWeight.Bold)
              } else {
                Icon(Icons.Default.Shield, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Register Admin & Access Dashboard", fontWeight = FontWeight.Bold, fontSize = 14.sp)
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Switch back to Login
        TextButton(
          onClick = { viewModel.setAdminAuthMode(AdminAuthMode.LOGIN) },
          modifier = Modifier.fillMaxWidth()
        ) {
          Text(
            text = "← Already registered? Return to Admin Sign In",
            color = AdminPrimaryCrimson,
            fontWeight = FontWeight.Bold
          )
        }
      }
    }
  }
}

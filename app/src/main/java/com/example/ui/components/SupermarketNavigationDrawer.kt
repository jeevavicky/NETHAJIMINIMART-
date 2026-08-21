package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.Assignment
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Discount
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.HeadsetMic
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Policy
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.SupermarketCategory
import com.example.ui.AppTab
import com.example.ui.ArtisanViewModel
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

private val BrightRed = Color(0xFFE50914)
private val DarkSlate = Color(0xFF0F172A)
private val BorderGray = Color(0xFFE2E8F0)
private val GroceryGreen = Color(0xFF00875A)

@Composable
fun SupermarketDrawerContent(
  viewModel: ArtisanViewModel,
  onCloseDrawer: () -> Unit,
  onNavigateToCategory: ((String) -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  val loggedInCustomer by viewModel.loggedInCustomer.collectAsState()
  val deliveryLocation by viewModel.deliveryLocation.collectAsState()
  val allCategories by viewModel.allSupermarketCategories.collectAsState()

  var showLocationModal by remember { mutableStateOf(false) }
  var showCustomerServiceModal by remember { mutableStateOf(false) }
  var showContactShopModal by remember { mutableStateOf(false) }
  var showPoliciesModal by remember { mutableStateOf(false) }
  var isCategorySubmenuExpanded by remember { mutableStateOf(false) }

  Surface(
    modifier = modifier
      .fillMaxHeight()
      .widthIn(max = 340.dp)
      .fillMaxWidth(0.85f),
    color = Color.White,
    shape = RoundedCornerShape(topEnd = 16.dp, bottomEnd = 16.dp),
    shadowElevation = 8.dp
  ) {
    Column(
      modifier = Modifier
        .fillMaxSize()
    ) {
      // 1. TOP HEADER (Store Name & Location)
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(start = 20.dp, end = 20.dp, top = 36.dp, bottom = 14.dp)
      ) {
        Text(
          text = "Nethaji Supermarket",
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Black,
          color = DarkSlate,
          fontSize = 21.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Location Selector Row
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFFF1F5F9))
            .clickable { showLocationModal = true }
            .padding(horizontal = 10.dp, vertical = 8.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Filled.LocationOn,
            contentDescription = "Delivery Location",
            tint = BrightRed,
            modifier = Modifier.size(18.dp)
          )

          Spacer(modifier = Modifier.width(6.dp))

          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "DELIVERING TO",
              fontSize = 9.sp,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF64748B)
            )
            Text(
              text = deliveryLocation,
              style = MaterialTheme.typography.bodySmall,
              fontWeight = FontWeight.Bold,
              color = DarkSlate,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }

          Icon(
            imageVector = Icons.Default.KeyboardArrowDown,
            contentDescription = "Change Location",
            tint = DarkSlate,
            modifier = Modifier.size(18.dp)
          )
        }
      }

      // 2. RED HIGHLIGHT BAR (Login / Register)
      Surface(
        modifier = Modifier
          .fillMaxWidth()
          .clickable {
            onCloseDrawer()
            viewModel.setTab(AppTab.ACCOUNT)
          }
          .testTag("drawer_login_register_banner"),
        color = BrightRed
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Column {
            Text(
              text = if (loggedInCustomer != null) loggedInCustomer!!.fullName else "Login / Register",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = Color.White,
              fontSize = 15.sp
            )
            if (loggedInCustomer != null) {
              Text(
                text = "${loggedInCustomer!!.membershipTier} • ${loggedInCustomer!!.rewardPoints} Pts",
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 11.sp
              )
            }
          }

          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
            contentDescription = "Open Account",
            tint = Color.White,
            modifier = Modifier.size(18.dp)
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      // 3. NAVIGATION MENU ITEMS
      Column(
        modifier = Modifier
          .weight(1f)
          .fillMaxWidth()
          .verticalScroll(rememberScrollState())
          .padding(vertical = 6.dp)
      ) {
        // Item 1: Browse
        DrawerMenuItem(
          icon = Icons.Outlined.Home,
          title = "Browse",
          onClick = {
            onCloseDrawer()
            viewModel.closeCategory()
            viewModel.setTab(AppTab.HOME)
          },
          testTag = "drawer_item_browse"
        )

        // Item 2: Shop by Category (with expandable sublist or direct category browsing)
        DrawerMenuItem(
          icon = Icons.Outlined.GridView,
          title = "Shop by Category",
          trailingIcon = if (isCategorySubmenuExpanded) Icons.Default.KeyboardArrowDown else Icons.Default.ChevronRight,
          onClick = {
            isCategorySubmenuExpanded = !isCategorySubmenuExpanded
          },
          testTag = "drawer_item_shop_by_category"
        )

        // Category Submenu Expansion
        AnimatedVisibility(
          visible = isCategorySubmenuExpanded,
          enter = expandVertically(),
          exit = shrinkVertically()
        ) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .background(Color(0xFFF8FAFC))
              .padding(vertical = 4.dp, horizontal = 12.dp)
          ) {
            allCategories.forEach { category ->
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .clip(RoundedCornerShape(8.dp))
                  .clickable {
                    onCloseDrawer()
                    viewModel.openCategory(category.id)
                    viewModel.setTab(AppTab.SHOP)
                    onNavigateToCategory?.invoke(category.id)
                  }
                  .padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Text(
                  text = category.iconEmoji,
                  fontSize = 16.sp
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                  text = category.title,
                  style = MaterialTheme.typography.bodyMedium,
                  color = DarkSlate,
                  fontWeight = FontWeight.Medium,
                  fontSize = 13.sp
                )
              }
            }
          }
        }

        // Item 3: Deals
        DrawerMenuItem(
          icon = Icons.Outlined.Discount,
          title = "Deals",
          onClick = {
            onCloseDrawer()
            viewModel.setTab(AppTab.DEALS)
          },
          testTag = "drawer_item_deals"
        )

        // Item 4: Customer Service
        DrawerMenuItem(
          icon = Icons.Outlined.HeadsetMic,
          title = "Customer Service",
          onClick = {
            showCustomerServiceModal = true
          },
          testTag = "drawer_item_customer_service"
        )

        // Item 5: Contact Shop
        DrawerMenuItem(
          icon = Icons.Outlined.Storefront,
          title = "Contact Shop",
          onClick = {
            showContactShopModal = true
          },
          testTag = "drawer_item_contact_shop"
        )

        // Item 6: Policies
        DrawerMenuItem(
          icon = Icons.Outlined.Assignment,
          title = "Policies",
          onClick = {
            showPoliciesModal = true
          },
          testTag = "drawer_item_policies"
        )

        // Item 7: Search
        DrawerMenuItem(
          icon = Icons.Outlined.Search,
          title = "Search",
          onClick = {
            onCloseDrawer()
            viewModel.setTab(AppTab.HOME)
          },
          testTag = "drawer_item_search"
        )

        // Item 8: Admin Dashboard
        DrawerMenuItem(
          icon = Icons.Outlined.AdminPanelSettings,
          title = "Admin Dashboard",
          onClick = {
            onCloseDrawer()
            viewModel.requestAdminAccess()
          },
          testTag = "drawer_item_admin"
        )
      }

      // 4. FOOTER (POWERED BY RODEO & VERSION)
      HorizontalDivider(color = BorderGray, thickness = 1.dp)

      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Left: POWERED BY VICKY
        Column {
          Text(
            text = "POWERED BY",
            style = MaterialTheme.typography.labelSmall,
            color = TextMuted,
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp
          )
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = "VICKY",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Black,
              color = Color(0xFF475569),
              fontSize = 15.sp
            )
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
              imageVector = Icons.Default.OpenInNew,
              contentDescription = null,
              tint = Color(0xFF94A3B8),
              modifier = Modifier.size(12.dp)
            )
          }
        }

        // Right: Version
        Text(
          text = "v5.04.08",
          style = MaterialTheme.typography.bodyMedium,
          fontWeight = FontWeight.Bold,
          color = DarkSlate,
          fontSize = 13.sp
        )
      }
    }
  }

  // -------------------------------------------------------------
  // MODALS & DIALOGS TRIGGERED FROM DRAWER
  // -------------------------------------------------------------

  // 1. Location Selector Modal
  if (showLocationModal) {
    var customLocInput by remember { mutableStateOf("") }

    AlertDialog(
      onDismissRequest = { showLocationModal = false },
      title = {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Filled.LocationOn, contentDescription = null, tint = BrightRed, modifier = Modifier.size(20.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text("Select Delivery Area", fontWeight = FontWeight.Bold)
        }
      },
      text = {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          Text(
            text = "Choose your delivery locality in and around Tirupathur for fastest 30-min doorstep delivery:",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
          )

          Spacer(modifier = Modifier.height(12.dp))

          viewModel.availableDeliveryLocations.forEach { loc ->
            val isSelected = deliveryLocation.contains(loc.take(15))
            Card(
              modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
                .clickable {
                  viewModel.setDeliveryLocation("Delivery to $loc", "$loc, Tirupathur, Tamil Nadu - 635601")
                  showLocationModal = false
                },
              shape = RoundedCornerShape(8.dp),
              colors = CardDefaults.cardColors(
                containerColor = if (isSelected) Color(0xFFE8F5E9) else Color(0xFFF8FAFC)
              ),
              border = androidx.compose.foundation.BorderStroke(
                1.dp,
                if (isSelected) GroceryGreen else BorderGray
              )
            ) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Text(
                  text = loc,
                  style = MaterialTheme.typography.bodyMedium,
                  fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                  color = DarkSlate
                )
                if (isSelected) {
                  Icon(Icons.Default.Check, contentDescription = null, tint = GroceryGreen, modifier = Modifier.size(18.dp))
                }
              }
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          OutlinedTextField(
            value = customLocInput,
            onValueChange = { customLocInput = it },
            label = { Text("Or enter custom address / landmark") },
            placeholder = { Text("e.g. 14 Gandhi Road, Tirupathur") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
          )
        }
      },
      confirmButton = {
        Button(
          onClick = {
            if (customLocInput.isNotBlank()) {
              viewModel.setDeliveryLocation("Delivery to ${customLocInput.trim()}", customLocInput.trim())
            }
            showLocationModal = false
          },
          colors = ButtonDefaults.buttonColors(containerColor = BrightRed)
        ) {
          Text("Set Location")
        }
      },
      dismissButton = {
        TextButton(onClick = { showLocationModal = false }) {
          Text("Close")
        }
      }
    )
  }

  // 2. Customer Service Modal
  if (showCustomerServiceModal) {
    AlertDialog(
      onDismissRequest = { showCustomerServiceModal = false },
      title = {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Outlined.HeadsetMic, contentDescription = null, tint = BrightRed, modifier = Modifier.size(22.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text("Customer Service", fontWeight = FontWeight.Bold)
        }
      },
      text = {
        Column {
          Text(
            text = "We are here to help you 7 days a week from 7:00 AM to 10:30 PM.",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
          )

          Spacer(modifier = Modifier.height(14.dp))

          // Phone Call Support
          Card(
            shape = RoundedCornerShape(10.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
            modifier = Modifier.fillMaxWidth()
          ) {
            Row(
              modifier = Modifier.padding(12.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Box(
                modifier = Modifier
                  .size(36.dp)
                  .clip(CircleShape)
                  .background(GroceryGreen.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
              ) {
                Icon(Icons.Default.Call, contentDescription = null, tint = GroceryGreen, modifier = Modifier.size(18.dp))
              }
              Spacer(modifier = Modifier.width(12.dp))
              Column {
                Text("Phone Helpline", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                Text("+91 98765 43210 / 04179-224466", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
              }
            }
          }

          Spacer(modifier = Modifier.height(8.dp))

          // Email Support
          Card(
            shape = RoundedCornerShape(10.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
            modifier = Modifier.fillMaxWidth()
          ) {
            Row(
              modifier = Modifier.padding(12.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Box(
                modifier = Modifier
                  .size(36.dp)
                  .clip(CircleShape)
                  .background(BrightRed.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
              ) {
                Icon(Icons.Default.Email, contentDescription = null, tint = BrightRed, modifier = Modifier.size(18.dp))
              }
              Spacer(modifier = Modifier.width(12.dp))
              Column {
                Text("Email Support", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                Text("support@nethajiminimart.com", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
              }
            }
          }
        }
      },
      confirmButton = {
        Button(
          onClick = { showCustomerServiceModal = false },
          colors = ButtonDefaults.buttonColors(containerColor = BrightRed)
        ) {
          Text("Got It")
        }
      }
    )
  }

  // 3. Contact Shop Modal
  if (showContactShopModal) {
    AlertDialog(
      onDismissRequest = { showContactShopModal = false },
      title = {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Outlined.Storefront, contentDescription = null, tint = BrightRed, modifier = Modifier.size(22.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text("Contact NETHAJI MINI MART", fontWeight = FontWeight.Bold)
        }
      },
      text = {
        Column {
          Text(text = "Store Address & Timings:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
          Spacer(modifier = Modifier.height(4.dp))
          Text(
            text = "📍 42, Main Bazaar Road, Near Clock Tower,\nTirupathur, Tamil Nadu - 635601",
            style = MaterialTheme.typography.bodyMedium,
            color = DarkSlate
          )

          Spacer(modifier = Modifier.height(12.dp))

          Text(text = "🕒 Working Hours:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
          Text(text = "Open All 7 Days: 7:00 AM – 10:30 PM", style = MaterialTheme.typography.bodyMedium, color = DarkSlate)

          Spacer(modifier = Modifier.height(12.dp))

          Text(text = "📞 Direct Line:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
          Text(text = "+91 98765 43210 / 04179-224466", style = MaterialTheme.typography.bodyMedium, color = DarkSlate)
        }
      },
      confirmButton = {
        Button(
          onClick = { showContactShopModal = false },
          colors = ButtonDefaults.buttonColors(containerColor = BrightRed)
        ) {
          Text("Close")
        }
      }
    )
  }

  // 4. Policies Modal
  if (showPoliciesModal) {
    AlertDialog(
      onDismissRequest = { showPoliciesModal = false },
      title = {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Outlined.Policy, contentDescription = null, tint = BrightRed, modifier = Modifier.size(22.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text("Store Policies & Guarantees", fontWeight = FontWeight.Bold)
        }
      },
      text = {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PolicyItem(
            title = "🚀 Fast 30-Minute Delivery",
            desc = "Guaranteed doorstep delivery across Tirupathur with temperature-controlled freshness."
          )
          Spacer(modifier = Modifier.height(8.dp))
          PolicyItem(
            title = "🥦 24-Hour Freshness Return Policy",
            desc = "No questions asked return or replacement within 24 hours if you are not 100% satisfied with produce or dairy."
          )
          Spacer(modifier = Modifier.height(8.dp))
          PolicyItem(
            title = "🏷️ Best Price & Quality Guarantee",
            desc = "Top brand groceries, daily essentials, and farm-fresh harvest at wholesale supermarket rates."
          )
          Spacer(modifier = Modifier.height(8.dp))
          PolicyItem(
            title = "🔒 100% Safe Payments",
            desc = "UPI, GPay, PhonePe, Cards, and Cash on Delivery accepted with instantaneous digital receipts."
          )
        }
      },
      confirmButton = {
        Button(
          onClick = { showPoliciesModal = false },
          colors = ButtonDefaults.buttonColors(containerColor = BrightRed)
        ) {
          Text("Close")
        }
      }
    )
  }
}

@Composable
private fun DrawerMenuItem(
  icon: ImageVector,
  title: String,
  trailingIcon: ImageVector? = null,
  onClick: () -> Unit,
  testTag: String = ""
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .clickable { onClick() }
      .padding(horizontal = 20.dp, vertical = 14.dp)
      .testTag(testTag),
    verticalAlignment = Alignment.CenterVertically
  ) {
    Icon(
      imageVector = icon,
      contentDescription = title,
      tint = DarkSlate,
      modifier = Modifier.size(24.dp)
    )

    Spacer(modifier = Modifier.width(18.dp))

    Text(
      text = title,
      style = MaterialTheme.typography.titleMedium,
      fontWeight = FontWeight.Bold,
      color = DarkSlate,
      fontSize = 15.sp,
      modifier = Modifier.weight(1f)
    )

    if (trailingIcon != null) {
      Icon(
        imageVector = trailingIcon,
        contentDescription = null,
        tint = DarkSlate,
        modifier = Modifier.size(20.dp)
      )
    }
  }
}

@Composable
private fun PolicyItem(title: String, desc: String) {
  Card(
    shape = RoundedCornerShape(8.dp),
    colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC)),
    modifier = Modifier.fillMaxWidth()
  ) {
    Column(modifier = Modifier.padding(10.dp)) {
      Text(text = title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall, color = DarkSlate)
      Spacer(modifier = Modifier.height(2.dp))
      Text(text = desc, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
    }
  }
}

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
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Forest
import androidx.compose.material.icons.filled.Handyman
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import com.example.data.local.entities.OrderEntity
import com.example.ui.ArtisanViewModel
import com.example.ui.components.RealTimeTrackingRouteCanvas
import com.example.ui.components.SecurityBadgeRow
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
fun OrderTrackingScreen(
  viewModel: ArtisanViewModel,
  modifier: Modifier = Modifier
) {
  val orders by viewModel.orders.collectAsState()
  val selectedOrderId by viewModel.selectedOrderId.collectAsState()

  val currentOrder = orders.find { it.orderId == selectedOrderId } ?: orders.firstOrNull()

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
  ) {
    // Header
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
      Text(
        text = "Real-Time Order Tracking",
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold,
        color = TextPrimary
      )
      Text(
        text = "Live telemetry from artisan workshop to your doorstep",
        style = MaterialTheme.typography.bodySmall,
        color = TextSecondary
      )
    }

    if (orders.isEmpty()) {
      Box(
        modifier = Modifier
          .fillMaxSize()
          .padding(32.dp),
        contentAlignment = Alignment.Center
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Icon(
            imageVector = Icons.Default.LocalShipping,
            contentDescription = null,
            tint = TextMuted,
            modifier = Modifier.size(56.dp)
          )
          Spacer(modifier = Modifier.height(12.dp))
          Text(
            text = "No active orders found",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
          )
          Spacer(modifier = Modifier.height(4.dp))
          Text(
            text = "Your placed artisan orders will appear here with live GPS tracking.",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
          )
        }
      }
    } else {
      LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(start = 16.dp, end = 16.dp, bottom = 90.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
      ) {
        // Order Selector Tabs if multiple orders exist
        if (orders.size > 1) {
          item {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
              horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              orders.forEach { o ->
                val isSelected = o.orderId == (currentOrder?.orderId)
                Surface(
                  modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { viewModel.selectOrder(o.orderId) },
                  color = if (isSelected) TerracottaPrimary else SandSurfaceVariant,
                  border = androidx.compose.foundation.BorderStroke(1.dp, if (isSelected) TerracottaPrimary else SandBorder),
                  shape = RoundedCornerShape(10.dp)
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    Text(
                      text = "#${o.orderId}",
                      style = MaterialTheme.typography.labelMedium,
                      fontWeight = FontWeight.Bold,
                      color = if (isSelected) Color.White else TextPrimary
                    )
                  }
                }
              }
            }
          }
        }

        if (currentOrder != null) {
          // REAL-TIME ANIMATED CANVAS MAP
          item {
            RealTimeTrackingRouteCanvas(
              progressPercent = currentOrder.trackingProgressPercent,
              statusCode = currentOrder.statusCode
            )
          }

          // Live ETA & Status Highlight Card
          item {
            Card(
              modifier = Modifier.fillMaxWidth(),
              shape = RoundedCornerShape(16.dp),
              colors = CardDefaults.cardColors(containerColor = SandSurface),
              elevation = CardDefaults.cardElevation(2.dp)
            ) {
              Column(modifier = Modifier.padding(16.dp)) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Column {
                    Text(
                      text = "Order #${currentOrder.orderId}",
                      style = MaterialTheme.typography.titleMedium,
                      fontWeight = FontWeight.Bold,
                      color = TextPrimary
                    )
                    Text(
                      text = currentOrder.itemsSummary,
                      style = MaterialTheme.typography.bodySmall,
                      color = TextSecondary,
                      maxLines = 1
                    )
                  }

                  Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (currentOrder.statusCode == 5) SuccessGreenContainer else TerracottaContainer
                  ) {
                    Text(
                      text = if (currentOrder.etaMinutes > 0) "ETA: ${currentOrder.etaMinutes} mins" else "Delivered ✓",
                      style = MaterialTheme.typography.labelSmall,
                      color = if (currentOrder.statusCode == 5) SuccessGreen else TerracottaDark,
                      fontWeight = FontWeight.Bold,
                      modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                  }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Progress Bar
                LinearProgressIndicator(
                  progress = { currentOrder.trackingProgressPercent },
                  modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                  color = TerracottaPrimary,
                  trackColor = SandBorder
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Location Callout
                Row(
                  modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(SandSurfaceVariant)
                    .padding(10.dp),
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = TerracottaPrimary,
                    modifier = Modifier.size(18.dp)
                  )
                  Spacer(modifier = Modifier.width(8.dp))
                  Text(
                    text = currentOrder.currentLocationDesc,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextPrimary,
                    fontWeight = FontWeight.Medium
                  )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Action to advance tracking simulation & trigger push notification
                Button(
                  onClick = { viewModel.advanceOrderTracking(currentOrder.orderId) },
                  modifier = Modifier
                    .fillMaxWidth()
                    .height(46.dp)
                    .testTag("advance_tracking_btn"),
                  shape = RoundedCornerShape(12.dp),
                  colors = ButtonDefaults.buttonColors(containerColor = SageSecondary)
                ) {
                  Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                  Spacer(modifier = Modifier.width(8.dp))
                  Text("Simulate Live Dispatch Progress 🚚", fontWeight = FontWeight.Bold)
                }
              }
            }
          }

          // TIMELINE STEP TRACKER
          item {
            Card(
              modifier = Modifier.fillMaxWidth(),
              shape = RoundedCornerShape(16.dp),
              colors = CardDefaults.cardColors(containerColor = SandSurface)
            ) {
              Column(modifier = Modifier.padding(16.dp)) {
                Text(
                  text = "Crafting & Dispatch Timeline",
                  style = MaterialTheme.typography.titleMedium,
                  fontWeight = FontWeight.Bold,
                  color = TextPrimary
                )

                Spacer(modifier = Modifier.height(14.dp))

                TrackingTimelineStep(
                  stepNumber = 1,
                  title = "Order Placed & 256-Bit Verified",
                  subtitle = "Secure payment authorized. Artisan studio notified.",
                  isCompleted = currentOrder.statusCode >= 1,
                  isActive = currentOrder.statusCode == 1,
                  isLast = false
                )

                TrackingTimelineStep(
                  stepNumber = 2,
                  title = "Studio Handcrafting & Kiln Firing",
                  subtitle = "Artisan shaping materials and applying non-toxic glazes.",
                  isCompleted = currentOrder.statusCode >= 2,
                  isActive = currentOrder.statusCode == 2,
                  isLast = false
                )

                TrackingTimelineStep(
                  stepNumber = 3,
                  title = "Quality Inspection & Eco Packaging",
                  subtitle = "Handmade artisan seal affixed. Boxed with recycled kraft paper.",
                  isCompleted = currentOrder.statusCode >= 3,
                  isActive = currentOrder.statusCode == 3,
                  isLast = false
                )

                TrackingTimelineStep(
                  stepNumber = 4,
                  title = "Out for Delivery (EcoCourier)",
                  subtitle = "Driver Leo Martinez is en route with your package.",
                  isCompleted = currentOrder.statusCode >= 4,
                  isActive = currentOrder.statusCode == 4,
                  isLast = false
                )

                TrackingTimelineStep(
                  stepNumber = 5,
                  title = "Delivered to Doorstep",
                  subtitle = "Safely received. Ready for unboxing & review!",
                  isCompleted = currentOrder.statusCode >= 5,
                  isActive = currentOrder.statusCode == 5,
                  isLast = true
                )
              }
            }
          }

          // COURIER & ARTISAN CONTACT CARD
          item {
            Card(
              modifier = Modifier.fillMaxWidth(),
              shape = RoundedCornerShape(16.dp),
              colors = CardDefaults.cardColors(containerColor = SandSurfaceVariant)
            ) {
              Column(modifier = Modifier.padding(16.dp)) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                      modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(TerracottaContainer),
                      contentAlignment = Alignment.Center
                    ) {
                      Icon(Icons.Default.LocalShipping, contentDescription = null, tint = TerracottaDark, modifier = Modifier.size(24.dp))
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                      Text(
                        text = currentOrder.courierDriverName,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                      )
                      Text(
                        text = currentOrder.courierPartner,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                      )
                    }
                  }

                  Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    IconButton(
                      onClick = { },
                      modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(SandSurface)
                        .border(1.dp, SandBorder, CircleShape)
                    ) {
                      Icon(Icons.Default.Call, contentDescription = "Call Courier", tint = SageSecondary, modifier = Modifier.size(18.dp))
                    }
                    IconButton(
                      onClick = { },
                      modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(SandSurface)
                        .border(1.dp, SandBorder, CircleShape)
                    ) {
                      Icon(Icons.Default.Message, contentDescription = "Message Courier", tint = TerracottaPrimary, modifier = Modifier.size(18.dp))
                    }
                  }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween
                ) {
                  Text("Shipping Destination:", style = MaterialTheme.typography.labelSmall, color = TextMuted)
                  Text("${currentOrder.shippingName}, ${currentOrder.shippingCity}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                }
              }
            }
          }
        }
      }
    }
  }
}

@Composable
fun TrackingTimelineStep(
  stepNumber: Int,
  title: String,
  subtitle: String,
  isCompleted: Boolean,
  isActive: Boolean,
  isLast: Boolean
) {
  Row(modifier = Modifier.fillMaxWidth()) {
    // Column for node & line
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      modifier = Modifier.width(32.dp)
    ) {
      Box(
        modifier = Modifier
          .size(24.dp)
          .clip(CircleShape)
          .background(
            when {
              isCompleted -> SuccessGreen
              isActive -> TerracottaPrimary
              else -> SandBorder
            }
          ),
        contentAlignment = Alignment.Center
      ) {
        if (isCompleted) {
          Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
        } else {
          Text(
            text = "$stepNumber",
            style = MaterialTheme.typography.labelSmall,
            fontSize = 11.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold
          )
        }
      }

      if (!isLast) {
        Box(
          modifier = Modifier
            .width(2.dp)
            .height(36.dp)
            .background(if (isCompleted) SuccessGreen else SandBorder)
        )
      }
    }

    Spacer(modifier = Modifier.width(12.dp))

    // Text content
    Column(modifier = Modifier.padding(bottom = if (isLast) 0.dp else 16.dp)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = if (isActive || isCompleted) FontWeight.Bold else FontWeight.Normal,
        color = if (isActive) TerracottaPrimary else if (isCompleted) TextPrimary else TextMuted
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

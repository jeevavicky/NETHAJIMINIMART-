package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.entities.NotificationEntity
import com.example.ui.AppTab
import com.example.ui.ArtisanViewModel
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
fun NotificationScreen(
  viewModel: ArtisanViewModel,
  modifier: Modifier = Modifier
) {
  val notifications by viewModel.notifications.collectAsState()
  val unreadCount by viewModel.unreadNotificationCount.collectAsState()
  var filter by remember { mutableStateOf("All") }

  val filteredNotifications = when (filter) {
    "Unread" -> notifications.filter { !it.isRead }
    "Orders" -> notifications.filter { it.type == "ORDER_STATUS" || it.type == "PAYMENT_CONFIRMED" }
    "Inventory" -> notifications.filter { it.type == "INVENTORY_ALERT" }
    else -> notifications
  }

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
  ) {
    // Header
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 12.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = "Push Notifications",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
          )
          if (unreadCount > 0) {
            Spacer(modifier = Modifier.width(8.dp))
            Surface(
              shape = CircleShape,
              color = TerracottaPrimary
            ) {
              Text(
                text = "$unreadCount",
                style = MaterialTheme.typography.labelSmall,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
              )
            }
          }
        }
        Text(
          text = "Real-time courier dispatch & artisan studio alerts",
          style = MaterialTheme.typography.bodySmall,
          color = TextSecondary
        )
      }

      if (unreadCount > 0) {
        IconButton(
          onClick = { viewModel.markAllNotificationsRead() },
          modifier = Modifier.testTag("mark_all_read_btn")
        ) {
          Icon(Icons.Default.DoneAll, contentDescription = "Mark all read", tint = TerracottaPrimary)
        }
      }
    }

    // Filter Chips & Test Notification Simulator Trigger
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 4.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        listOf("All", "Unread", "Orders", "Inventory").forEach { f ->
          FilterChip(
            selected = filter == f,
            onClick = { filter = f },
            label = { Text(f, fontSize = 12.sp) },
            colors = FilterChipDefaults.filterChipColors(
              selectedContainerColor = TerracottaPrimary,
              selectedLabelColor = Color.White
            )
          )
        }
      }

      Button(
        onClick = { viewModel.triggerSimulatedPushNotification() },
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = SageSecondary),
        modifier = Modifier.testTag("trigger_test_push_btn")
      ) {
        Icon(Icons.Default.NotificationsActive, contentDescription = null, modifier = Modifier.size(14.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text("Simulate Push", fontSize = 11.sp, fontWeight = FontWeight.Bold)
      }
    }

    if (filteredNotifications.isEmpty()) {
      Box(
        modifier = Modifier
          .fillMaxSize()
          .padding(32.dp),
        contentAlignment = Alignment.Center
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Icon(
            imageVector = Icons.Default.Notifications,
            contentDescription = null,
            tint = TextMuted,
            modifier = Modifier.size(52.dp)
          )
          Spacer(modifier = Modifier.height(12.dp))
          Text(
            text = "No notifications yet",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
          )
          Spacer(modifier = Modifier.height(4.dp))
          Text(
            text = "Status updates from artisans and couriers will appear here instantly.",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
          )
        }
      }
    } else {
      LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 90.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        items(filteredNotifications, key = { it.id }) { notif ->
          NotificationItemCard(
            notification = notif,
            onClick = {
              viewModel.markNotificationRead(notif.id)
              if (notif.relatedOrderId != null) {
                viewModel.selectOrder(notif.relatedOrderId)
                viewModel.setTab(AppTab.ORDERS)
              } else if (notif.type == "INVENTORY_ALERT") {
                viewModel.setTab(AppTab.SHOP)
              }
            },
            onDelete = { viewModel.deleteNotification(notif.id) }
          )
        }
      }
    }
  }
}

@Composable
fun NotificationItemCard(
  notification: NotificationEntity,
  onClick: () -> Unit,
  onDelete: () -> Unit,
  modifier: Modifier = Modifier
) {
  val (icon, iconColor, containerColor) = when (notification.type) {
    "ORDER_STATUS" -> Triple(Icons.Default.LocalShipping, TerracottaDark, TerracottaContainer)
    "PAYMENT_CONFIRMED" -> Triple(Icons.Default.Payment, SuccessGreen, SuccessGreenContainer)
    "INVENTORY_ALERT" -> Triple(Icons.Default.LocalFireDepartment, WarningAmber, AmberContainer)
    else -> Triple(Icons.Default.Palette, SageSecondary, SageContainer)
  }

  Card(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(14.dp))
      .clickable { onClick() },
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(
      containerColor = if (notification.isRead) SandSurface else SandSurfaceVariant
    ),
    border = androidx.compose.foundation.BorderStroke(
      1.dp,
      if (!notification.isRead) TerracottaPrimary.copy(alpha = 0.5f) else SandBorder
    )
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      verticalAlignment = Alignment.Top
    ) {
      Box(
        modifier = Modifier
          .size(40.dp)
          .clip(CircleShape)
          .background(containerColor),
        contentAlignment = Alignment.Center
      ) {
        Icon(imageVector = icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(20.dp))
      }

      Spacer(modifier = Modifier.width(12.dp))

      Column(modifier = Modifier.weight(1f)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = notification.title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = if (!notification.isRead) FontWeight.Bold else FontWeight.SemiBold,
            color = TextPrimary,
            modifier = Modifier.weight(1f)
          )

          if (!notification.isRead) {
            Box(
              modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(TerracottaPrimary)
            )
          }
        }

        Spacer(modifier = Modifier.height(3.dp))

        Text(
          text = notification.body,
          style = MaterialTheme.typography.bodySmall,
          color = TextSecondary,
          lineHeight = 17.sp
        )

        Spacer(modifier = Modifier.height(6.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          if (notification.relatedOrderId != null) {
            Text(
              text = "Tap to Track #${notification.relatedOrderId} ➔",
              style = MaterialTheme.typography.labelSmall,
              color = TerracottaPrimary,
              fontWeight = FontWeight.Bold,
              fontSize = 11.sp
            )
          } else {
            Spacer(modifier = Modifier.width(1.dp))
          }

          IconButton(
            onClick = onDelete,
            modifier = Modifier.size(24.dp)
          ) {
            Icon(Icons.Default.DeleteOutline, contentDescription = "Delete", tint = TextMuted, modifier = Modifier.size(16.dp))
          }
        }
      }
    }
  }
}

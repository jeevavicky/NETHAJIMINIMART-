package com.example.ui.components

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

data class SamplePresetImage(
  val title: String,
  val url: String,
  val category: String
)

val SAMPLE_GROCERY_IMAGES = listOf(
  SamplePresetImage(
    title = "Fresh Banana",
    url = "https://images.unsplash.com/photo-1571771894821-ce9b6c11b08e?w=500&auto=format&fit=crop&q=60",
    category = "Fruits"
  ),
  SamplePresetImage(
    title = "Red Tomatoes",
    url = "https://images.unsplash.com/photo-1546470427-e26264be0b11?w=500&auto=format&fit=crop&q=60",
    category = "Vegetables"
  ),
  SamplePresetImage(
    title = "Red Onions",
    url = "https://images.unsplash.com/photo-1618512496248-a07fe83aa8cb?w=500&auto=format&fit=crop&q=60",
    category = "Vegetables"
  ),
  SamplePresetImage(
    title = "Farm Milk",
    url = "https://images.unsplash.com/photo-1550583724-b2692b85b150?w=500&auto=format&fit=crop&q=60",
    category = "Dairy"
  ),
  SamplePresetImage(
    title = "Artisan Bread",
    url = "https://images.unsplash.com/photo-1509440159596-0249088772ff?w=500&auto=format&fit=crop&q=60",
    category = "Bakery"
  ),
  SamplePresetImage(
    title = "Crunchy Chips",
    url = "https://images.unsplash.com/photo-1566478989037-eec170784d0b?w=500&auto=format&fit=crop&q=60",
    category = "Snacks"
  ),
  SamplePresetImage(
    title = "Aromatic Spices",
    url = "https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=500&auto=format&fit=crop&q=60",
    category = "Spices"
  ),
  SamplePresetImage(
    title = "Green Apples",
    url = "https://images.unsplash.com/photo-1619546813926-a78fa6372cd2?w=500&auto=format&fit=crop&q=60",
    category = "Fruits"
  ),
  SamplePresetImage(
    title = "Morning Coffee",
    url = "https://images.unsplash.com/photo-1514432324607-a09d9b4aefdd?w=500&auto=format&fit=crop&q=60",
    category = "Beverages"
  )
)

val PRESET_ILLUSTRATION_THEMES = listOf(
  "raw_green_banana" to "Green Banana",
  "banana_yellaki" to "Yellaki Banana",
  "red_onion" to "Red Onion",
  "fresh_tomato" to "Fresh Tomato",
  "banana_robusta" to "Robusta Banana",
  "sweet_lime" to "Sweet Lime",
  "bread_loaf" to "Bakery Bread",
  "potato_chips" to "Snack Chips",
  "milk_packet" to "Dairy Milk",
  "fresh_paneer" to "Fresh Paneer",
  "tea_leaf" to "Tea & Coffee",
  "atta_flour" to "Wheat Atta",
  "toor_dal" to "Pulses & Dal",
  "spices" to "Spices",
  "baby_cereal" to "Baby Care",
  "corn_flakes" to "Cereals"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImagePickerBottomSheet(
  title: String,
  currentImage: String? = null,
  onDismiss: () -> Unit,
  onImageSelected: (String) -> Unit
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  var selectedTab by remember { mutableStateOf("GALLERY") } // "GALLERY", "URL", "PRESETS"
  var inputUrl by remember { mutableStateOf(currentImage ?: "") }
  var previewUri by remember { mutableStateOf<String?>(currentImage) }

  // Gallery Picker Launcher
  val galleryLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.GetContent()
  ) { uri: Uri? ->
    uri?.let {
      val uriString = it.toString()
      previewUri = uriString
      inputUrl = uriString
      onImageSelected(uriString)
      onDismiss()
    }
  }

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = Color(0xFFF8FAFC),
    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 20.dp)
        .padding(bottom = 36.dp)
        .verticalScroll(rememberScrollState())
    ) {
      // Header
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column {
          Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0F172A)
          )
          Text(
            text = "Select from gallery, enter URL, or choose photo presets",
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF64748B)
          )
        }

        IconButton(onClick = onDismiss) {
          Icon(Icons.Default.Close, contentDescription = "Close", tint = Color(0xFF64748B))
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      // Tab selector
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        FilterChip(
          selected = selectedTab == "GALLERY",
          onClick = { selectedTab = "GALLERY" },
          label = { Text("Photo Gallery") },
          leadingIcon = { Icon(Icons.Default.AddPhotoAlternate, contentDescription = null, modifier = Modifier.size(16.dp)) },
          colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = Color(0xFF00875A),
            selectedLabelColor = Color.White,
            selectedLeadingIconColor = Color.White
          )
        )
        FilterChip(
          selected = selectedTab == "PRESETS",
          onClick = { selectedTab = "PRESETS" },
          label = { Text("Presets") },
          leadingIcon = { Icon(Icons.Default.Image, contentDescription = null, modifier = Modifier.size(16.dp)) },
          colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = Color(0xFF00875A),
            selectedLabelColor = Color.White,
            selectedLeadingIconColor = Color.White
          )
        )
        FilterChip(
          selected = selectedTab == "URL",
          onClick = { selectedTab = "URL" },
          label = { Text("Image Link") },
          leadingIcon = { Icon(Icons.Default.Link, contentDescription = null, modifier = Modifier.size(16.dp)) },
          colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = Color(0xFF00875A),
            selectedLabelColor = Color.White,
            selectedLeadingIconColor = Color.White
          )
        )
      }

      Spacer(modifier = Modifier.height(16.dp))

      // Live Preview Box if available
      if (!previewUri.isNullOrBlank()) {
        Card(
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = Color.White),
          modifier = Modifier
            .fillMaxWidth()
            .height(170.dp)
            .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(16.dp))
        ) {
          Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            AsyncImage(
              model = previewUri,
              contentDescription = "Selected Image Preview",
              contentScale = ContentScale.Fit,
              modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
            )
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = Color(0xAA000000),
              modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(8.dp)
            ) {
              Text(
                text = "Preview",
                color = Color.White,
                fontSize = 11.sp,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
              )
            }
          }
        }
        Spacer(modifier = Modifier.height(16.dp))
      }

      // Tab Contents
      when (selectedTab) {
        "GALLERY" -> {
          Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier
              .fillMaxWidth()
              .clickable { galleryLauncher.launch("image/*") }
              .border(1.5.dp, Color(0xFFCBD5E1), RoundedCornerShape(16.dp))
              .padding(vertical = 28.dp, horizontal = 16.dp),
            elevation = CardDefaults.cardElevation(0.dp)
          ) {
            Column(
              modifier = Modifier.fillMaxWidth(),
              horizontalAlignment = Alignment.CenterHorizontally
            ) {
              Box(
                modifier = Modifier
                  .size(56.dp)
                  .background(Color(0xFFE6F4EA), CircleShape),
                contentAlignment = Alignment.Center
              ) {
                Icon(
                  imageVector = Icons.Default.PhotoCamera,
                  contentDescription = "Pick Image",
                  tint = Color(0xFF00875A),
                  modifier = Modifier.size(28.dp)
                )
              }

              Spacer(modifier = Modifier.height(12.dp))

              Text(
                text = "Tap to Pick from Device Gallery",
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A),
                fontSize = 15.sp
              )

              Spacer(modifier = Modifier.height(4.dp))

              Text(
                text = "Supports JPEG, PNG, WEBP files",
                color = Color(0xFF64748B),
                fontSize = 12.sp
              )

              Spacer(modifier = Modifier.height(16.dp))

              Button(
                onClick = { galleryLauncher.launch("image/*") },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00875A))
              ) {
                Icon(Icons.Default.AddPhotoAlternate, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Open Photo Gallery", fontWeight = FontWeight.Bold)
              }
            }
          }
        }

        "PRESETS" -> {
          Column(modifier = Modifier.fillMaxWidth()) {
            Text(
              text = "High Quality Supermarket Presets",
              fontWeight = FontWeight.Bold,
              fontSize = 14.sp,
              color = Color(0xFF0F172A)
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(
              horizontalArrangement = Arrangement.spacedBy(10.dp),
              modifier = Modifier.fillMaxWidth()
            ) {
              items(SAMPLE_GROCERY_IMAGES) { sample ->
                Card(
                  shape = RoundedCornerShape(12.dp),
                  colors = CardDefaults.cardColors(containerColor = Color.White),
                  modifier = Modifier
                    .width(130.dp)
                    .clickable {
                      previewUri = sample.url
                      inputUrl = sample.url
                      onImageSelected(sample.url)
                      onDismiss()
                    }
                    .border(
                      width = if (previewUri == sample.url) 2.dp else 1.dp,
                      color = if (previewUri == sample.url) Color(0xFF00875A) else Color(0xFFE2E8F0),
                      shape = RoundedCornerShape(12.dp)
                    )
                ) {
                  Column(modifier = Modifier.fillMaxWidth()) {
                    AsyncImage(
                      model = sample.url,
                      contentDescription = sample.title,
                      contentScale = ContentScale.Crop,
                      modifier = Modifier
                        .fillMaxWidth()
                        .height(90.dp)
                        .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                    )
                    Text(
                      text = sample.title,
                      fontWeight = FontWeight.SemiBold,
                      fontSize = 12.sp,
                      color = Color(0xFF1E293B),
                      modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                    )
                  }
                }
              }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
              text = "Or choose procedural vector theme",
              fontWeight = FontWeight.Bold,
              fontSize = 14.sp,
              color = Color(0xFF0F172A)
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(
              horizontalArrangement = Arrangement.spacedBy(10.dp),
              modifier = Modifier.fillMaxWidth()
            ) {
              items(PRESET_ILLUSTRATION_THEMES) { (themeKey, name) ->
                Card(
                  shape = RoundedCornerShape(12.dp),
                  colors = CardDefaults.cardColors(containerColor = Color.White),
                  modifier = Modifier
                    .width(120.dp)
                    .clickable {
                      onImageSelected("theme://$themeKey")
                      onDismiss()
                    }
                    .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(12.dp))
                ) {
                  Column(
                    modifier = Modifier
                      .fillMaxWidth()
                      .padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                  ) {
                    SupermarketProductIllustration(
                      themeKey = themeKey,
                      modifier = Modifier.size(60.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                      text = name,
                      fontSize = 11.sp,
                      fontWeight = FontWeight.Medium,
                      color = Color(0xFF334155)
                    )
                  }
                }
              }
            }
          }
        }

        "URL" -> {
          Column(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
              value = inputUrl,
              onValueChange = {
                inputUrl = it
                previewUri = it.trim()
              },
              label = { Text("Web Image URL (HTTPS)") },
              placeholder = { Text("https://example.com/item.jpg") },
              modifier = Modifier.fillMaxWidth(),
              shape = RoundedCornerShape(12.dp),
              colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF00875A),
                focusedLabelColor = Color(0xFF00875A)
              ),
              singleLine = true
            )

            Spacer(modifier = Modifier.height(14.dp))

            Button(
              onClick = {
                if (inputUrl.isNotBlank()) {
                  onImageSelected(inputUrl.trim())
                  onDismiss()
                }
              },
              enabled = inputUrl.isNotBlank(),
              modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
              shape = RoundedCornerShape(12.dp),
              colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00875A))
            ) {
              Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(18.dp))
              Spacer(modifier = Modifier.width(8.dp))
              Text("Apply Image URL", fontWeight = FontWeight.Bold)
            }
          }
        }
      }
    }
  }
}

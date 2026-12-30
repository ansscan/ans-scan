package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.PictureAsPdf
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.AnsButtonHeight
import com.example.ui.theme.AnsIconSize
import com.example.ui.theme.AnsRadius
import com.example.ui.theme.AnsSpacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainQuickAddSheet(
  onDismiss: () -> Unit,
  onCameraClick: () -> Unit,
  onImportImageClick: () -> Unit,
  onImportPdfClick: () -> Unit,
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = MaterialTheme.colorScheme.surface,
    shape = RoundedCornerShape(topStart = AnsRadius.sheetTop, topEnd = AnsRadius.sheetTop),
    properties = ModalBottomSheetProperties(shouldDismissOnBackPress = true),
  ) {
    BackHandler(onBack = onDismiss)
    Column(
      modifier =
        Modifier.fillMaxWidth()
          .navigationBarsPadding()
          .padding(horizontal = AnsSpacing.lg)
          .padding(bottom = AnsSpacing.lg)
          .testTag("main_quick_add_sheet"),
      verticalArrangement = Arrangement.spacedBy(AnsSpacing.sm),
    ) {
      Text(
        text = stringResource(R.string.quick_add_sheet_title),
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface,
      )

      QuickAddOptionRow(
        icon = Icons.Outlined.PhotoCamera,
        title = stringResource(R.string.quick_add_camera),
        subtitle = stringResource(R.string.quick_add_camera_desc),
        accentColor = MaterialTheme.colorScheme.primary,
        accentBg = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
        onClick = {
          onDismiss()
          onCameraClick()
        },
        tag = "quick_add_camera_option",
      )

      QuickAddOptionRow(
        icon = Icons.Outlined.PhotoLibrary,
        title = stringResource(R.string.quick_add_import_image),
        subtitle = stringResource(R.string.quick_add_import_image_desc),
        accentColor = MaterialTheme.colorScheme.secondary,
        accentBg = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
        onClick = {
          onDismiss()
          onImportImageClick()
        },
        tag = "quick_add_import_image_option",
      )

      QuickAddOptionRow(
        icon = Icons.Outlined.PictureAsPdf,
        title = stringResource(R.string.quick_add_import_pdf),
        subtitle = stringResource(R.string.quick_add_import_pdf_desc),
        accentColor = Color(0xFFF59E0B),
        accentBg = Color(0x24F59E0B),
        onClick = {
          onDismiss()
          onImportPdfClick()
        },
        tag = "quick_add_import_pdf_option",
      )

      Spacer(modifier = Modifier.height(AnsSpacing.xxs))
    }
  }
}

@Composable
private fun QuickAddOptionRow(
  icon: ImageVector,
  title: String,
  subtitle: String,
  accentColor: Color,
  accentBg: Color,
  onClick: () -> Unit,
  tag: String,
) {
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(AnsRadius.md),
    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
    modifier = Modifier.fillMaxWidth().heightIn(min = AnsButtonHeight.inspection).testTag(tag),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = AnsSpacing.cardPadding, vertical = AnsSpacing.sm),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(AnsSpacing.sm),
    ) {
      Box(
        modifier =
          Modifier.size(AnsIconSize.tileBadge)
            .background(accentBg, RoundedCornerShape(AnsRadius.sm)),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = accentColor,
          modifier = Modifier.size(AnsIconSize.md),
        )
      }
      Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
          text = title,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.SemiBold,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = subtitle,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
  }
}

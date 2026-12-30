package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.AddAPhoto
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.ScannedDocument
import com.example.ui.components.AsyncPageThumbnail
import com.example.ui.components.TextInputDialog
import com.example.ui.theme.AnsButtonHeight
import com.example.ui.theme.AnsIconSize
import com.example.ui.theme.AnsRadius
import com.example.ui.theme.AnsSpacing
import com.example.ui.theme.PaperBorder
import com.example.ui.theme.PaperSurface
import com.example.ui.theme.PaperWhite
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuickCaptureReviewScreen(
  document: ScannedDocument,
  currentPageIndex: Int,
  hasUnsavedChanges: Boolean,
  pageFileProvider: (docId: String, fileName: String) -> File,
  onSelectPage: (Int) -> Unit,
  onRenameDocument: (String) -> Unit,
  onDeletePage: (Int) -> Unit,
  onSaveClick: () -> Unit,
  onShareClick: () -> Unit,
  onContinueScanClick: () -> Unit,
  onOpenFullViewerClick: (Int) -> Unit,
  onDiscardClick: () -> Unit,
) {
  var showDiscardConfirm by remember { mutableStateOf(false) }
  var showRenameDialog by remember { mutableStateOf(false) }

  val safeIndex =
    if (document.pages.isEmpty()) 0 else currentPageIndex.coerceIn(0, document.pages.lastIndex)
  val currentPage = document.pages.getOrNull(safeIndex)

  val handleBack: () -> Unit = {
    if (hasUnsavedChanges && document.pages.isNotEmpty()) {
      showDiscardConfirm = true
    } else {
      onDiscardClick()
    }
  }

  BackHandler(onBack = handleBack)

  Scaffold(
    containerColor = MaterialTheme.colorScheme.background,
    topBar = {
      TopAppBar(
        colors =
          TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = MaterialTheme.colorScheme.onSurface,
            navigationIconContentColor = MaterialTheme.colorScheme.onSurface,
            actionIconContentColor = MaterialTheme.colorScheme.onSurface,
          ),
        navigationIcon = {
          IconButton(
            onClick = handleBack,
            modifier = Modifier.testTag("quick_review_back_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
              contentDescription = stringResource(R.string.navigate_back),
            )
          }
        },
        title = {
          Column(
            modifier =
              Modifier.clickable { showRenameDialog = true }
                .testTag("quick_review_title_button"),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(AnsSpacing.xxs),
            ) {
              Text(
                text = document.name,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f, fill = false),
              )
              Icon(
                imageVector = Icons.Outlined.Edit,
                contentDescription = stringResource(R.string.rename),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(16.dp),
              )
            }
            Text(
              text =
                "${stringResource(R.string.quick_review_title)} • ${
                  pluralStringResource(R.plurals.pages_count, document.pageCount, document.pageCount)
                }",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        },
        actions = {
          TextButton(
            onClick = { onOpenFullViewerClick(safeIndex) },
            modifier = Modifier.height(AnsButtonHeight.compact).testTag("quick_review_full_edit_button"),
          ) {
            Icon(
              imageVector = Icons.Outlined.Tune,
              contentDescription = null,
              modifier = Modifier.size(AnsIconSize.sm),
            )
            Spacer(modifier = Modifier.width(AnsSpacing.xxs))
            Text(
              text = stringResource(R.string.quick_review_full_edit),
              style = MaterialTheme.typography.labelLarge,
            )
          }
        },
      )
    },
    bottomBar = {
      Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 3.dp,
        border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
      ) {
        Column(
          modifier =
            Modifier.fillMaxWidth()
              .navigationBarsPadding()
              .padding(horizontal = AnsSpacing.screenHorizontal, vertical = AnsSpacing.sm),
          verticalArrangement = Arrangement.spacedBy(AnsSpacing.sm),
        ) {
          // Page thumbnails strip
          if (document.pages.isNotEmpty()) {
            LazyRow(
              contentPadding = PaddingValues(horizontal = 2.dp),
              horizontalArrangement = Arrangement.spacedBy(AnsSpacing.xs),
              modifier = Modifier.fillMaxWidth().testTag("quick_review_thumbnails"),
            ) {
              itemsIndexed(
                items = document.pages,
                key = { _, page -> page.id },
              ) { index, page ->
                val selected = index == safeIndex
                Surface(
                  onClick = { onSelectPage(index) },
                  shape = RoundedCornerShape(AnsRadius.sm),
                  color = PaperSurface,
                  border =
                    BorderStroke(
                      width = if (selected) 2.dp else 1.dp,
                      color =
                        if (selected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f),
                    ),
                  modifier =
                    Modifier.width(58.dp)
                      .aspectRatio(0.75f)
                      .testTag("quick_review_thumb_$index"),
                ) {
                  Box(modifier = Modifier.fillMaxSize()) {
                    AsyncPageThumbnail(
                      file = pageFileProvider(document.id, page.fileName),
                      rotationDegrees = page.rotationDegrees,
                      filter = page.effectiveFilter(document.filter),
                      contentDescription = stringResource(R.string.page_thumbnail_desc, index + 1),
                      maxDimension = 260,
                      contentScale = ContentScale.Crop,
                      noteAnnotation = page.noteAnnotation,
                      modifier = Modifier.fillMaxSize(),
                    )
                    Surface(
                      shape = CircleShape,
                      color =
                        if (selected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                      modifier = Modifier.align(Alignment.BottomStart).padding(3.dp).size(18.dp),
                    ) {
                      Box(contentAlignment = Alignment.Center) {
                        Text(
                          text = (index + 1).toString(),
                          style = MaterialTheme.typography.labelSmall,
                          color =
                            if (selected) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onSurface,
                        )
                      }
                    }
                  }
                }
              }
            }
          }

          // Primary actions: احفظ / شارك / كمّل مسح
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(AnsSpacing.xs),
          ) {
            Button(
              onClick = onSaveClick,
              enabled = document.pages.isNotEmpty(),
              shape = RoundedCornerShape(AnsRadius.md),
              colors =
                ButtonDefaults.buttonColors(
                  containerColor = MaterialTheme.colorScheme.primary,
                  contentColor = MaterialTheme.colorScheme.onPrimary,
                ),
              contentPadding = PaddingValues(horizontal = AnsSpacing.sm),
              modifier =
                Modifier.weight(1f)
                  .height(AnsButtonHeight.primary)
                  .testTag("quick_review_save_button"),
            ) {
              Icon(
                imageVector = Icons.Outlined.Check,
                contentDescription = null,
                modifier = Modifier.size(AnsIconSize.sm),
              )
              Spacer(modifier = Modifier.width(AnsSpacing.xxs))
              Text(
                text = stringResource(R.string.quick_review_save),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
              )
            }

            FilledTonalButton(
              onClick = onShareClick,
              enabled = document.pages.isNotEmpty(),
              shape = RoundedCornerShape(AnsRadius.md),
              contentPadding = PaddingValues(horizontal = AnsSpacing.sm),
              modifier =
                Modifier.weight(1f)
                  .height(AnsButtonHeight.primary)
                  .testTag("quick_review_share_button"),
            ) {
              Icon(
                imageVector = Icons.Outlined.Share,
                contentDescription = null,
                modifier = Modifier.size(AnsIconSize.sm),
              )
              Spacer(modifier = Modifier.width(AnsSpacing.xxs))
              Text(
                text = stringResource(R.string.quick_review_share),
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
              )
            }

            OutlinedButton(
              onClick = onContinueScanClick,
              shape = RoundedCornerShape(AnsRadius.md),
              contentPadding = PaddingValues(horizontal = AnsSpacing.sm),
              modifier =
                Modifier.weight(1.15f)
                  .height(AnsButtonHeight.primary)
                  .testTag("quick_review_continue_scan_button"),
            ) {
              Icon(
                imageVector = Icons.Outlined.AddAPhoto,
                contentDescription = null,
                modifier = Modifier.size(AnsIconSize.sm),
              )
              Spacer(modifier = Modifier.width(AnsSpacing.xxs))
              Text(
                text = stringResource(R.string.quick_review_continue_scan),
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }
        }
      }
    },
  ) { innerPadding ->
    // Light paper-white reading area while chrome stays dark
    Box(
      modifier =
        Modifier.fillMaxSize()
          .padding(innerPadding)
          .background(PaperWhite)
          .testTag("quick_review_paper_canvas"),
      contentAlignment = Alignment.Center,
    ) {
      if (currentPage == null) {
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(AnsSpacing.sm),
          modifier = Modifier.padding(AnsSpacing.xl),
        ) {
          Text(
            text = stringResource(R.string.review_no_pages_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.background,
          )
          Button(
            onClick = onContinueScanClick,
            shape = RoundedCornerShape(AnsRadius.md),
            modifier = Modifier.height(AnsButtonHeight.primary),
          ) {
            Icon(Icons.Outlined.AddAPhoto, contentDescription = null, modifier = Modifier.size(AnsIconSize.sm))
            Spacer(modifier = Modifier.width(AnsSpacing.xs))
            Text(stringResource(R.string.quick_review_continue_scan))
          }
        }
      } else {
        Surface(
          shape = RoundedCornerShape(AnsRadius.sm),
          color = PaperSurface,
          border = BorderStroke(1.dp, PaperBorder),
          shadowElevation = 2.dp,
          modifier =
            Modifier.fillMaxSize()
              .padding(horizontal = AnsSpacing.md, vertical = AnsSpacing.sm),
        ) {
          AsyncPageThumbnail(
            file = pageFileProvider(document.id, currentPage.fileName),
            rotationDegrees = currentPage.rotationDegrees,
            filter = currentPage.effectiveFilter(document.filter),
            contentDescription = stringResource(R.string.page_thumbnail_desc, safeIndex + 1),
            maxDimension = 1800,
            contentScale = ContentScale.Fit,
            noteAnnotation = currentPage.noteAnnotation,
            modifier = Modifier.fillMaxSize().padding(AnsSpacing.xs),
          )
        }

        // Top page indicator + quick delete current page button
        Row(
          modifier =
            Modifier.align(Alignment.TopCenter)
              .fillMaxWidth()
              .padding(horizontal = AnsSpacing.lg, vertical = AnsSpacing.md),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Surface(
            shape = RoundedCornerShape(999.dp),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
          ) {
            Text(
              text = stringResource(R.string.page_viewer_title, safeIndex + 1, document.pageCount),
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.onSurface,
              modifier = Modifier.padding(horizontal = AnsSpacing.sm, vertical = AnsSpacing.xxs),
            )
          }

          if (document.pageCount > 1) {
            Surface(
              shape = CircleShape,
              color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
            ) {
              IconButton(
                onClick = { onDeletePage(safeIndex) },
                modifier = Modifier.testTag("quick_review_delete_page_button"),
              ) {
                Icon(
                  imageVector = Icons.Outlined.DeleteOutline,
                  contentDescription = stringResource(R.string.delete_page),
                  tint = MaterialTheme.colorScheme.error,
                )
              }
            }
          }
        }
      }
    }
  }

  if (showRenameDialog) {
    TextInputDialog(
      title = stringResource(R.string.rename_document_title),
      label = stringResource(R.string.document_name_hint),
      initialValue = document.name,
      confirmLabel = stringResource(R.string.save),
      onDismiss = { showRenameDialog = false },
      onConfirm = { newName ->
        showRenameDialog = false
        onRenameDocument(newName)
      },
    )
  }

  if (showDiscardConfirm) {
    AlertDialog(
      onDismissRequest = { showDiscardConfirm = false },
      title = { Text(stringResource(R.string.confirm_discard_scan_title)) },
      text = { Text(stringResource(R.string.confirm_discard_scan_message)) },
      confirmButton = {
        TextButton(
          onClick = {
            showDiscardConfirm = false
            onSaveClick()
          },
          modifier = Modifier.height(AnsButtonHeight.compact).testTag("quick_review_dialog_save"),
        ) {
          Text(stringResource(R.string.quick_review_save))
        }
      },
      dismissButton = {
        TextButton(
          onClick = {
            showDiscardConfirm = false
            onDiscardClick()
          },
          modifier = Modifier.height(AnsButtonHeight.compact).testTag("quick_review_dialog_discard"),
        ) {
          Text(stringResource(R.string.discard), color = MaterialTheme.colorScheme.error)
        }
      },
    )
  }
}
